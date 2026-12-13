package com.ecoland.view;

import com.ecoland.model.AmenagementRoute;
import com.ecoland.model.DechetProduction;
import com.ecoland.service.EnvironnementService;
import com.ecoland.utils.AlertUtils;
import com.ecoland.utils.ValidationUtils;

import javafx.beans.property.SimpleDoubleProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.geometry.Insets;
import javafx.scene.control.*;
import javafx.scene.layout.*;

import java.time.LocalDate;

public class EnvironnementView extends ScrollPane {

    private final EnvironnementService service = new EnvironnementService();

    private final TableView<DechetProduction> tableDechets = new TableView<>();
    private final TableView<AmenagementRoute> tableRoutes = new TableView<>();

    public EnvironnementView() {

        setFitToWidth(true);

        VBox root = new VBox(16);
        root.setPadding(new Insets(20));

        Label titre = new Label(
                "Module C — Économie Circulaire : Valorisation des Déchets & Routes Rurales"
        );

        titre.getStyleClass().add("page-title");

        // TABLEAU DES DÉCHETS

        TableColumn<DechetProduction, String> dType =
                new TableColumn<>("Type de déchet");

        dType.setCellValueFactory(d ->
                new SimpleStringProperty(d.getValue().getTypeDechet()));

        TableColumn<DechetProduction, Number> dGen =
                new TableColumn<>("Généré (kg)");

        dGen.setCellValueFactory(d ->
                new SimpleDoubleProperty(d.getValue().getQteGenereeKg()));

        TableColumn<DechetProduction, Number> dRec =
                new TableColumn<>("Récupéré (kg)");

        dRec.setCellValueFactory(d ->
                new SimpleDoubleProperty(d.getValue().getQteRecupereeKg()));

        TableColumn<DechetProduction, Number> dVal =
                new TableColumn<>("Valorisé Matériau (kg)");

        dVal.setCellValueFactory(d ->
                new SimpleDoubleProperty(d.getValue().getQteValoriseeKg()));

        TableColumn<DechetProduction, String> dTaux =
                new TableColumn<>("Taux Valorisation");

        dTaux.setCellValueFactory(d ->
                new SimpleStringProperty(
                        String.format("%.1f %%",
                                d.getValue().calculerTauxValorisation())
                ));

        tableDechets.getColumns().addAll(
                dType, dGen, dRec, dVal, dTaux
        );

        tableDechets.setColumnResizePolicy(
                TableView.CONSTRAINED_RESIZE_POLICY
        );

        tableDechets.setPrefHeight(180);

        // VALORISATION DES DÉCHETS

        TextField txtValPlus = new TextField();
        txtValPlus.setPromptText("Quantité à valoriser (kg)");

        Button btnValoriser = new Button(
                "Transformer en Matériau Routier"
        );

        btnValoriser.getStyleClass().add("btn-primary");

        btnValoriser.setOnAction(e -> {

            try {

                DechetProduction sel =
                        tableDechets.getSelectionModel().getSelectedItem();

                if (sel == null) {
                    throw new IllegalArgumentException(
                            "Sélectionnez un lot de déchets dans le tableau."
                    );
                }

                double qte = ValidationUtils.parseDoubleStrictementPositif(
                        txtValPlus.getText(),
                        "Quantité à valoriser"
                );

                service.valoriserDechet(sel, qte);

                txtValPlus.clear();

                rafraichir();

                AlertUtils.info(
                        "Valorisation enregistrée",
                        "Les déchets ont été transformés en matériau routier."
                );

            } catch (IllegalArgumentException ex) {

                AlertUtils.erreur(
                        "Valorisation impossible",
                        ex.getMessage()
                );
            }
        });

        FlowPane formValorisation = new FlowPane(
                10, 10, txtValPlus, btnValoriser
        );

        // ENREGISTREMENT D'UN NOUVEAU LOT DE DÉCHETS

        Label lblNouveauDechet =
                new Label("Enregistrer un nouveau lot de déchets");

        lblNouveauDechet.getStyleClass().add("section-title");

        TextField txtTypeD = new TextField();
        txtTypeD.setPromptText("Type de déchet");

        TextField txtGenD = new TextField();
        txtGenD.setPromptText("Quantité générée (kg)");

        TextField txtRecD = new TextField();
        txtRecD.setPromptText("Quantité récupérée (kg)");

        TextField txtValD = new TextField();
        txtValD.setPromptText("Quantité valorisée (kg)");

        DatePicker dpDechet = new DatePicker(LocalDate.now());

        Button btnAjoutDechet = new Button("Enregistrer le Déchet");

        btnAjoutDechet.getStyleClass().add("btn-secondary");

        btnAjoutDechet.setOnAction(e -> {

            try {

                ValidationUtils.verifierNonVide(
                        txtTypeD.getText(),
                        "Type de déchet"
                );

                double generee =
                        ValidationUtils.parseDoubleStrictementPositif(
                                txtGenD.getText(),
                                "Quantité générée"
                        );

                double recuperee =
                        ValidationUtils.parseDoublePositif(
                                txtRecD.getText(),
                                "Quantité récupérée"
                        );

                double valorisee =
                        ValidationUtils.parseDoublePositif(
                                txtValD.getText(),
                                "Quantité valorisée"
                        );

                if (dpDechet.getValue() == null) {
                    throw new IllegalArgumentException(
                            "Sélectionnez la date."
                    );
                }

                service.enregistrerDechet(
                        txtTypeD.getText().trim(),
                        generee,
                        recuperee,
                        valorisee,
                        dpDechet.getValue()
                );

                txtTypeD.clear();
                txtGenD.clear();
                txtRecD.clear();
                txtValD.clear();

                rafraichir();

            } catch (IllegalArgumentException ex) {

                AlertUtils.erreur(
                        "Saisie invalide",
                        ex.getMessage()
                );
            }
        });

        FlowPane formDechet = new FlowPane(
                10, 10,
                txtTypeD,
                txtGenD,
                txtRecD,
                txtValD,
                dpDechet,
                btnAjoutDechet
        );

        // ROUTES RURALES

        Label lblRoutes = new Label(
                "Aménagement des Routes Rurales (matériau issu des déchets)"
        );

        lblRoutes.getStyleClass().add("section-title");

        TableColumn<AmenagementRoute, String> rZone =
                new TableColumn<>("Zone concernée");

        rZone.setCellValueFactory(d ->
                new SimpleStringProperty(d.getValue().getZoneConcernee()));

        TableColumn<AmenagementRoute, Number> rKm =
                new TableColumn<>("Km aménagés");

        rKm.setCellValueFactory(d ->
                new SimpleDoubleProperty(d.getValue().getKmAmenages()));

        TableColumn<AmenagementRoute, Number> rMat =
                new TableColumn<>("Matériau utilisé (kg)");

        rMat.setCellValueFactory(d ->
                new SimpleDoubleProperty(d.getValue().getQteMateriauKg()));

        TableColumn<AmenagementRoute, String> rDate =
                new TableColumn<>("Date d'intervention");

        rDate.setCellValueFactory(d ->
                new SimpleStringProperty(
                        d.getValue().getDateIntervention().toString()
                ));

        tableRoutes.getColumns().addAll(rZone, rKm, rMat, rDate);

        tableRoutes.setColumnResizePolicy(
                TableView.CONSTRAINED_RESIZE_POLICY
        );

        tableRoutes.setPrefHeight(170);

        // FORMULAIRE DES ROUTES

        TextField txtZone = new TextField();
        txtZone.setPromptText("Zone concernée");

        TextField txtKm = new TextField();
        txtKm.setPromptText("Km aménagés");

        TextField txtMateriau = new TextField();
        txtMateriau.setPromptText("Matériau utilisé (kg)");

        DatePicker dpRoute = new DatePicker(LocalDate.now());

        Button btnAjoutRoute =
                new Button("Enregistrer l'Aménagement");

        btnAjoutRoute.getStyleClass().add("btn-primary");

        btnAjoutRoute.setOnAction(e -> {

            try {

                ValidationUtils.verifierNonVide(
                        txtZone.getText(),
                        "Zone concernée"
                );

                double km =
                        ValidationUtils.parseDoubleStrictementPositif(
                                txtKm.getText(),
                                "Km aménagés"
                        );

                double materiau =
                        ValidationUtils.parseDoubleStrictementPositif(
                                txtMateriau.getText(),
                                "Matériau utilisé"
                        );

                if (dpRoute.getValue() == null) {
                    throw new IllegalArgumentException(
                            "Sélectionnez la date d'intervention."
                    );
                }

                service.enregistrerRoute(
                        txtZone.getText().trim(),
                        km,
                        materiau,
                        dpRoute.getValue()
                );

                txtZone.clear();
                txtKm.clear();
                txtMateriau.clear();

                rafraichir();

            } catch (IllegalArgumentException ex) {

                AlertUtils.erreur(
                        "Saisie invalide",
                        ex.getMessage()
                );
            }
        });

        // SUPPRESSION D'UN AMÉNAGEMENT

        Button btnSuppRoute = new Button("Supprimer la sélection");

        btnSuppRoute.getStyleClass().add("btn-danger");

        btnSuppRoute.setOnAction(e -> {

            AmenagementRoute cible =
                    tableRoutes.getSelectionModel().getSelectedItem();

            if (cible == null) {

                AlertUtils.erreur(
                        "Sélection requise",
                        "Sélectionnez un aménagement dans le tableau."
                );

                return;
            }

            if (AlertUtils.confirmer(
                    "Confirmation",
                    "Supprimer l'aménagement « "
                            + cible.getZoneConcernee()
                            + " » ?"
            )) {

                service.supprimerRoute(cible);

                rafraichir();
            }
        });

        FlowPane formRoute = new FlowPane(
                10, 10,
                txtZone,
                txtKm,
                txtMateriau,
                dpRoute,
                btnAjoutRoute,
                btnSuppRoute
        );

        rafraichir();

        root.getChildren().addAll(
                titre,
                tableDechets,
                formValorisation,
                lblNouveauDechet,
                formDechet,
                lblRoutes,
                tableRoutes,
                formRoute
        );

        setContent(root);
    }

    private void rafraichir() {

        tableDechets.setItems(
                FXCollections.observableArrayList(service.listerDechets())
        );

        tableRoutes.setItems(
                FXCollections.observableArrayList(service.listerRoutes())
        );
    }
}
