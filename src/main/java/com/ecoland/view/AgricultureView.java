
package com.ecoland.view;

import com.ecoland.model.Agriculteur;
import com.ecoland.model.RecolteLivraison;
import com.ecoland.service.AgricultureService;
import com.ecoland.utils.AlertUtils;
import com.ecoland.utils.ValidationUtils;

import javafx.beans.property.SimpleDoubleProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.geometry.Insets;
import javafx.scene.control.*;
import javafx.scene.layout.*;

import java.time.LocalDate;

public class AgricultureView extends ScrollPane {

    private final AgricultureService service = new AgricultureService();
    private final TableView<Agriculteur> tableAgri = new TableView<>();
    private final TableView<RecolteLivraison> tableRecoltes = new TableView<>();
    private final ComboBox<Agriculteur> cmbAgriRecolte = new ComboBox<>();

    public AgricultureView() {

        setFitToWidth(true);

        VBox root = new VBox(16);
        root.setPadding(new Insets(20));

        Label titre = new Label("Module A — Gestion Agricole (Kesra & Fdhoul)");
        titre.getStyleClass().add("page-title");

        // PARTIE 1 : CRUD AGRICULTEURS

        TextField txtRecherche = new TextField();
        txtRecherche.setPromptText("Rechercher un agriculteur par nom, village ou téléphone...");

        txtRecherche.textProperty().addListener((obs, o, n) ->
            tableAgri.setItems(FXCollections.observableArrayList(
                service.rechercherAgriculteurs(n)
            ))
        );

        TableColumn<Agriculteur, String> cNom = new TableColumn<>("Nom");
        cNom.setCellValueFactory(d ->
            new SimpleStringProperty(d.getValue().getNom())
        );

        TableColumn<Agriculteur, String> cOrigine = new TableColumn<>("Origine");
        cOrigine.setCellValueFactory(d ->
            new SimpleStringProperty(d.getValue().getOrigine())
        );

        TableColumn<Agriculteur, String> cTel = new TableColumn<>("Téléphone");
        cTel.setCellValueFactory(d ->
            new SimpleStringProperty(d.getValue().getTelephone())
        );

        TableColumn<Agriculteur, Number> cDu = new TableColumn<>("Total Dû (DT)");
        cDu.setCellValueFactory(d ->
            new SimpleDoubleProperty(d.getValue().getTotalDu())
        );

        TableColumn<Agriculteur, Number> cPaye = new TableColumn<>("Total Payé (DT)");
        cPaye.setCellValueFactory(d ->
            new SimpleDoubleProperty(d.getValue().getTotalPaye())
        );

        TableColumn<Agriculteur, Number> cReste = new TableColumn<>("Reste à Payer (DT)");
        cReste.setCellValueFactory(d ->
            new SimpleDoubleProperty(d.getValue().getSoldeRestant())
        );

        tableAgri.getColumns().addAll(cNom, cOrigine, cTel, cDu, cPaye, cReste);
        tableAgri.setColumnResizePolicy(TableView.CONSTRAINED_RESIZE_POLICY);
        tableAgri.setPrefHeight(200);

        TextField txtNom = new TextField();
        txtNom.setPromptText("Nom complet");

        ComboBox<String> cmbGenre = new ComboBox<>(
            FXCollections.observableArrayList("Homme", "Femme")
        );
        cmbGenre.getSelectionModel().selectFirst();

        TextField txtEmail = new TextField();
        txtEmail.setPromptText("Email");

        TextField txtAdresse = new TextField();
        txtAdresse.setPromptText("Adresse");

        TextField txtTel = new TextField();
        txtTel.setPromptText("Téléphone");

        TextField txtOrigine = new TextField();
        txtOrigine.setPromptText("Origine (Kesra / Fdhoul)");

        tableAgri.getSelectionModel().selectedItemProperty().addListener((obs, ancien, choisi) -> {
            if (choisi != null) {
                txtNom.setText(choisi.getNom());
                txtEmail.setText(choisi.getEmail());
                txtAdresse.setText(choisi.getAdresse());
                txtTel.setText(choisi.getTelephone());
                txtOrigine.setText(choisi.getOrigine());
            }
        });

        Button btnAjouter = new Button("Ajouter Agriculteur");
        btnAjouter.getStyleClass().add("btn-primary");

        btnAjouter.setOnAction(e -> {
            try {
                ValidationUtils.verifierNonVide(txtNom.getText(), "Nom complet");
                ValidationUtils.verifierNonVide(txtEmail.getText(), "Email");
                ValidationUtils.verifierNonVide(txtAdresse.getText(), "Adresse");
                ValidationUtils.verifierNonVide(txtTel.getText(), "Téléphone");
                ValidationUtils.verifierNonVide(txtOrigine.getText(), "Origine");

                service.ajouterAgriculteur(
                    txtNom.getText().trim(),
                    cmbGenre.getValue(),
                    txtEmail.getText().trim(),
                    txtAdresse.getText().trim(),
                    txtTel.getText().trim(),
                    txtOrigine.getText().trim()
                );

                viderFormulaire(txtNom, txtEmail, txtAdresse, txtTel, txtOrigine);
                rafraichir();

            } catch (IllegalArgumentException ex) {
                AlertUtils.erreur("Saisie invalide", ex.getMessage());
            }
        });

        Button btnModifier = new Button("Modifier la sélection");
        btnModifier.getStyleClass().add("btn-secondary");

        btnModifier.setOnAction(e -> {
            try {
                Agriculteur cible = tableAgri.getSelectionModel().getSelectedItem();

                if (cible == null) {
                    throw new IllegalArgumentException(
                        "Sélectionnez un agriculteur dans le tableau."
                    );
                }

                ValidationUtils.verifierNonVide(txtNom.getText(), "Nom complet");
                ValidationUtils.verifierNonVide(txtAdresse.getText(), "Adresse");
                ValidationUtils.verifierNonVide(txtTel.getText(), "Téléphone");
                ValidationUtils.verifierNonVide(txtOrigine.getText(), "Origine");

                service.modifierAgriculteur(
                    cible,
                    txtNom.getText().trim(),
                    txtAdresse.getText().trim(),
                    txtTel.getText().trim(),
                    txtOrigine.getText().trim()
                );

                rafraichir();

            } catch (IllegalArgumentException ex) {
                AlertUtils.erreur("Saisie invalide", ex.getMessage());
            }
        });

        Button btnSupprimer = new Button("Supprimer la sélection");
        btnSupprimer.getStyleClass().add("btn-danger");

        btnSupprimer.setOnAction(e -> {
            Agriculteur cible = tableAgri.getSelectionModel().getSelectedItem();

            if (cible == null) {
                AlertUtils.erreur(
                    "Sélection requise",
                    "Sélectionnez un agriculteur dans le tableau."
                );
                return;
            }

            if (AlertUtils.confirmer(
                "Confirmation",
                "Supprimer l'agriculteur " + cible.getNom() + " ?"
            )) {
                service.supprimerAgriculteur(cible);
                rafraichir();
            }
        });

        // Paiement d'un solde restant

        TextField txtMontantPaiement = new TextField();
        txtMontantPaiement.setPromptText("Montant à payer (DT)");

        Button btnPayer = new Button("Enregistrer un paiement");
        btnPayer.getStyleClass().add("btn-secondary");

        btnPayer.setOnAction(e -> {
            try {
                Agriculteur cible = tableAgri.getSelectionModel().getSelectedItem();

                if (cible == null) {
                    throw new IllegalArgumentException(
                        "Sélectionnez un agriculteur dans le tableau."
                    );
                }

                double montant = ValidationUtils.parseDoubleStrictementPositif(
                    txtMontantPaiement.getText(),
                    "Montant du paiement"
                );

                service.payerAgriculteur(cible, montant);
                txtMontantPaiement.clear();
                rafraichir();

            } catch (IllegalArgumentException ex) {
                AlertUtils.erreur("Paiement refusé", ex.getMessage());
            }
        });

        FlowPane formAgri = new FlowPane(
            10, 10, txtNom, cmbGenre, txtEmail, txtAdresse, txtTel, txtOrigine
        );

        FlowPane actionsAgri = new FlowPane(
            10, 10, btnAjouter, btnModifier, btnSupprimer
        );

        FlowPane paiementAgri = new FlowPane(
            10, 10, txtMontantPaiement, btnPayer
        );

        // PARTIE 2 : RÉCOLTES ET LIVRAISONS

        Label lblRecoltes = new Label("Récoltes & Livraisons à l'usine");
        lblRecoltes.getStyleClass().add("section-title");

        cmbAgriRecolte.setPromptText("Agriculteur");

        DatePicker dpDate = new DatePicker(LocalDate.now());

        TextField txtParcelle = new TextField();
        txtParcelle.setPromptText("Parcelle");

        TextField txtQteRec = new TextField();
        txtQteRec.setPromptText("Quantité récoltée (kg)");

        TextField txtQteLiv = new TextField();
        txtQteLiv.setPromptText("Quantité livrée (kg)");

        TextField txtQteAcc = new TextField();
        txtQteAcc.setPromptText("Quantité acceptée (kg)");

        TextField txtPrixKg = new TextField();
        txtPrixKg.setPromptText("Prix au kg (DT)");

        TextField txtPaiementImmediat = new TextField();
        txtPaiementImmediat.setPromptText("Paiement immédiat (DT, 0 si aucun)");

        Button btnEnregistrer = new Button("Enregistrer la Récolte / Livraison");
        btnEnregistrer.getStyleClass().add("btn-primary");

        btnEnregistrer.setOnAction(e -> {
            try {
                Agriculteur ag = cmbAgriRecolte.getValue();

                if (ag == null) {
                    throw new IllegalArgumentException("Sélectionnez un agriculteur.");
                }

                if (dpDate.getValue() == null) {
                    throw new IllegalArgumentException("Sélectionnez la date de livraison.");
                }

                ValidationUtils.verifierNonVide(txtParcelle.getText(), "Parcelle");

                double qteRec = ValidationUtils.parseDoubleStrictementPositif(
                    txtQteRec.getText(),
                    "Quantité récoltée"
                );

                double qteLiv = ValidationUtils.parseDoubleStrictementPositif(
                    txtQteLiv.getText(),
                    "Quantité livrée"
                );

                double qteAcc = ValidationUtils.parseDoublePositif(
                    txtQteAcc.getText(),
                    "Quantité acceptée"
                );

                double prix = ValidationUtils.parseDoubleStrictementPositif(
                    txtPrixKg.getText(),
                    "Prix au kg"
                );

                double paiement = txtPaiementImmediat.getText() == null
                    || txtPaiementImmediat.getText().trim().isEmpty()
                    ? 0.0
                    : ValidationUtils.parseDoublePositif(
                        txtPaiementImmediat.getText(),
                        "Paiement immédiat"
                    );

                service.enregistrerRecolteLivraison(
                    ag,
                    dpDate.getValue(),
                    txtParcelle.getText().trim(),
                    qteRec,
                    qteLiv,
                    qteAcc,
                    prix,
                    paiement
                );

                viderFormulaire(
                    txtParcelle,
                    txtQteRec,
                    txtQteLiv,
                    txtQteAcc,
                    txtPrixKg,
                    txtPaiementImmediat
                );

                rafraichir();

                AlertUtils.info(
                    "Livraison enregistrée",
                    "La récolte a été enregistrée et le stock de figues a été mis à jour."
                );

            } catch (IllegalArgumentException ex) {
                AlertUtils.erreur("Saisie invalide", ex.getMessage());
            }
        });

        TableColumn<RecolteLivraison, String> rDate = new TableColumn<>("Date");
        rDate.setCellValueFactory(d ->
            new SimpleStringProperty(d.getValue().getDate().toString())
        );

        TableColumn<RecolteLivraison, String> rAgri = new TableColumn<>("Agriculteur");
        rAgri.setCellValueFactory(d ->
            new SimpleStringProperty(d.getValue().getNomAgriculteur())
        );

        TableColumn<RecolteLivraison, String> rParcelle = new TableColumn<>("Parcelle");
        rParcelle.setCellValueFactory(d ->
            new SimpleStringProperty(d.getValue().getParcelle())
        );

        TableColumn<RecolteLivraison, Number> rRec = new TableColumn<>("Récoltée (kg)");
        rRec.setCellValueFactory(d ->
            new SimpleDoubleProperty(d.getValue().getQteRecoltee())
        );

        TableColumn<RecolteLivraison, Number> rLiv = new TableColumn<>("Livrée (kg)");
        rLiv.setCellValueFactory(d ->
            new SimpleDoubleProperty(d.getValue().getQteLivree())
        );

        TableColumn<RecolteLivraison, Number> rAcc = new TableColumn<>("Acceptée (kg)");
        rAcc.setCellValueFactory(d ->
            new SimpleDoubleProperty(d.getValue().getQteAcceptee())
        );

        TableColumn<RecolteLivraison, Number> rPrix = new TableColumn<>("Prix/kg (DT)");
        rPrix.setCellValueFactory(d ->
            new SimpleDoubleProperty(d.getValue().getPrixKg())
        );

        TableColumn<RecolteLivraison, String> rValeur = new TableColumn<>("Valeur (DT)");
        rValeur.setCellValueFactory(d ->
            new SimpleStringProperty(
                String.format("%.2f", d.getValue().calculerValeur())
            )
        );

        tableRecoltes.getColumns().addAll(
            rDate, rAgri, rParcelle, rRec, rLiv, rAcc, rPrix, rValeur
        );

        tableRecoltes.setColumnResizePolicy(TableView.CONSTRAINED_RESIZE_POLICY);
        tableRecoltes.setPrefHeight(220);

        FlowPane formRecolte = new FlowPane(
            10, 10,
            cmbAgriRecolte,
            dpDate,
            txtParcelle,
            txtQteRec,
            txtQteLiv,
            txtQteAcc,
            txtPrixKg,
            txtPaiementImmediat,
            btnEnregistrer
        );

        rafraichir();

        root.getChildren().addAll(
            titre,
            txtRecherche,
            tableAgri,
            formAgri,
            actionsAgri,
            paiementAgri,
            lblRecoltes,
            formRecolte,
            tableRecoltes
        );

        setContent(root);
    }

    private void rafraichir() {
        tableAgri.setItems(
            FXCollections.observableArrayList(service.listerAgriculteurs())
        );

        tableRecoltes.setItems(
            FXCollections.observableArrayList(service.listerRecoltes())
        );

        cmbAgriRecolte.setItems(
            FXCollections.observableArrayList(service.listerAgriculteurs())
        );
    }

    private void viderFormulaire(TextField... champs) {
        for (TextField champ : champs) {
            champ.clear();
        }
    }
}
