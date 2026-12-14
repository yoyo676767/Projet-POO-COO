*
package com.ecoland.view;

import com.ecoland.model.Ouvriere;
import com.ecoland.service.ProductionRHService;
import com.ecoland.utils.AlertUtils;
import com.ecoland.utils.ValidationUtils;
import javafx.beans.property.SimpleDoubleProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.geometry.Insets;
import javafx.scene.control.*;
import javafx.scene.layout.*;

public class RHView extends VBox {

    private final ProductionRHService service = new ProductionRHService();
    private final TableView<Ouvriere> table = new TableView<>();

    public RHView() {
        setSpacing(14);
        setPadding(new Insets(20));

        Label titre = new Label("Module B3 — Ressources Humaines & Rémunération des Ouvrières");
        titre.getStyleClass().add("page-title");

        TextField txtSearch = new TextField();
        txtSearch.setPromptText("Rechercher une ouvrière par nom, poste ou matricule...");

        txtSearch.textProperty().addListener((obs, o, n) ->
                table.setItems(FXCollections.observableArrayList(service.rechercherOuvrieres(n)))
        );

        TableColumn<Ouvriere, String> cMat = new TableColumn<>("Matricule");
        cMat.setCellValueFactory(d ->
                new SimpleStringProperty(d.getValue().getMatricule()));

        TableColumn<Ouvriere, String> cNom = new TableColumn<>("Nom complet");
        cNom.setCellValueFactory(d ->
                new SimpleStringProperty(d.getValue().getNom()));

        TableColumn<Ouvriere, String> cPoste = new TableColumn<>("Poste");
        cPoste.setCellValueFactory(d ->
                new SimpleStringProperty(d.getValue().getPoste()));

        TableColumn<Ouvriere, Number> cHeures = new TableColumn<>("Heures");
        cHeures.setCellValueFactory(d ->
                new SimpleDoubleProperty(d.getValue().getHeuresTravaillees()));

        TableColumn<Ouvriere, Number> cDu = new TableColumn<>("Salaire Dû (DT)");
        cDu.setCellValueFactory(d ->
                new SimpleDoubleProperty(d.getValue().calculerMontantDu()));

        TableColumn<Ouvriere, Number> cPaye = new TableColumn<>("Versé (DT)");
        cPaye.setCellValueFactory(d ->
                new SimpleDoubleProperty(d.getValue().getTotalPaye()));

        TableColumn<Ouvriere, Number> cReste = new TableColumn<>("Reste à Payer (DT)");
        cReste.setCellValueFactory(d ->
                new SimpleDoubleProperty(d.getValue().getSoldeRestant()));

        table.getColumns().addAll(cMat, cNom, cPoste, cHeures, cDu, cPaye, cReste);
        table.setColumnResizePolicy(TableView.CONSTRAINED_RESIZE_POLICY);
        table.setPrefHeight(280);

        TextField txtNom = new TextField();
        txtNom.setPromptText("Nom ouvrière");

        TextField txtMat = new TextField();
        txtMat.setPromptText("Matricule (ex: OUV-03)");

        TextField txtPoste = new TextField();
        txtPoste.setPromptText("Poste atelier");

        TextField txtTaux = new TextField();
        txtTaux.setPromptText("Taux horaire (DT/h)");

        ComboBox<String> cmbGenre = new ComboBox<>(
                FXCollections.observableArrayList("Femme", "Homme")
        );
        cmbGenre.getSelectionModel().selectFirst();

        Button btnAjouter = new Button("Recruter une ouvrière");
        btnAjouter.getStyleClass().add("btn-primary");

        btnAjouter.setOnAction(e -> {
            try {
                ValidationUtils.verifierNonVide(txtNom.getText(), "Nom ouvrière");
                ValidationUtils.verifierNonVide(txtMat.getText(), "Matricule");
                ValidationUtils.verifierNonVide(txtPoste.getText(), "Poste atelier");

                double taux = ValidationUtils.parseDoubleStrictementPositif(
                        txtTaux.getText(), "Taux horaire"
                );

                service.ajouterOuvriere(
                        txtNom.getText().trim(),
                        cmbGenre.getValue(),
                        txtMat.getText().trim(),
                        txtPoste.getText().trim(),
                        taux
                );

                txtNom.clear();
                txtMat.clear();
                txtPoste.clear();
                txtTaux.clear();

                rafraichir();

            } catch (IllegalArgumentException ex) {
                AlertUtils.erreur("Saisie invalide", ex.getMessage());
            }
        });

        Button btnSupprimer = new Button("Supprimer la sélection");
        btnSupprimer.getStyleClass().add("btn-danger");

        btnSupprimer.setOnAction(e -> {
            Ouvriere cible = table.getSelectionModel().getSelectedItem();

            if (cible == null) {
                AlertUtils.erreur(
                        "Sélection requise",
                        "Sélectionnez une ouvrière dans le tableau."
                );
                return;
            }

            if (AlertUtils.confirmer(
                    "Confirmation",
                    "Supprimer " + cible.getNom() + " du personnel ?"
            )) {
                service.supprimerOuvriere(cible);
                rafraichir();
            }
        });

        Label lblSaisie = new Label(
                "Saisie des heures et versement des salaires (ouvrière sélectionnée)"
        );
        lblSaisie.getStyleClass().add("section-title");

        TextField txtHeures = new TextField();
        txtHeures.setPromptText("Heures travaillées à ajouter");

        Button btnHeures = new Button("Ajouter les heures");
        btnHeures.getStyleClass().add("btn-secondary");

        btnHeures.setOnAction(e -> {
            try {
                Ouvriere cible = table.getSelectionModel().getSelectedItem();

                if (cible == null) {
                    throw new IllegalArgumentException(
                            "Sélectionnez une ouvrière dans le tableau."
                    );
                }

                double heures = ValidationUtils.parseDoubleStrictementPositif(
                        txtHeures.getText(), "Heures travaillées"
                );

                service.ajouterHeures(cible, heures);
                txtHeures.clear();
                rafraichir();

            } catch (IllegalArgumentException ex) {
                AlertUtils.erreur("Saisie invalide", ex.getMessage());
            }
        });

        TextField txtVersement = new TextField();
        txtVersement.setPromptText("Montant versé (DT)");

        Button btnPayer = new Button("Verser le salaire");
        btnPayer.getStyleClass().add("btn-secondary");

        btnPayer.setOnAction(e -> {
            try {
                Ouvriere cible = table.getSelectionModel().getSelectedItem();

                if (cible == null) {
                    throw new IllegalArgumentException(
                            "Sélectionnez une ouvrière dans le tableau."
                    );
                }

                double montant = ValidationUtils.parseDoubleStrictementPositif(
                        txtVersement.getText(), "Montant versé"
                );

                service.payerOuvriere(cible, montant);
                txtVersement.clear();
                rafraichir();

            } catch (IllegalArgumentException ex) {
                AlertUtils.erreur("Versement refusé", ex.getMessage());
            }
        });

        FlowPane formRecrutement = new FlowPane(
                10, 10,
                txtNom, cmbGenre, txtMat, txtPoste, txtTaux,
                btnAjouter, btnSupprimer
        );

        FlowPane formHeures = new FlowPane(10, 10, txtHeures, btnHeures);
        FlowPane formPaiement = new FlowPane(10, 10, txtVersement, btnPayer);

        rafraichir();

        getChildren().addAll(
                titre, txtSearch, table, formRecrutement,
                lblSaisie, formHeures, formPaiement
        );
    }

    private void rafraichir() {
        table.setItems(
                FXCollections.observableArrayList(service.listerOuvrieres())
        );
    }
}
