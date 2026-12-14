
package com.ecoland.view;

import com.ecoland.model.LotProduction;
import com.ecoland.model.Machine;
import com.ecoland.model.ProduitFini;
import com.ecoland.service.CommercialService;
import com.ecoland.service.IndustrieService;
import com.ecoland.service.ProductionRHService;
import com.ecoland.utils.AlertUtils;
import com.ecoland.utils.ValidationUtils;
import javafx.beans.property.SimpleDoubleProperty;
import javafx.beans.property.SimpleIntegerProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.geometry.Insets;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import java.time.LocalDate;

public class ProductionView extends VBox {

    private final ProductionRHService prodService = new ProductionRHService();
    private final CommercialService commService = new CommercialService();
    private final IndustrieService indusService = new IndustrieService();

    private final TableView<LotProduction> tableLots = new TableView<>();
    private final Label lblStock = new Label();
    private final ComboBox<ProduitFini> cmbProduit = new ComboBox<>();
    private final ComboBox<Machine> cmbMachine = new ComboBox<>();

    public ProductionView() {
        setSpacing(14);
        setPadding(new Insets(20));

        Label titre = new Label("Module B2 — Pilotage des Lots de Production");
        titre.getStyleClass().add("page-title");

        VBox stockBanner = new VBox(
                4,
                new Label("STOCK DE FIGUES DISPONIBLE POUR LA PRODUCTION"),
                lblStock
        );
        stockBanner.getStyleClass().add("card");
        lblStock.getStyleClass().add("kpi-value");

        cmbProduit.setPromptText("Produit à fabriquer");
        cmbMachine.setPromptText("Machine utilisée");

        TextField txtMpKg = new TextField();
        txtMpKg.setPromptText("Figues consommées (kg)");

        TextField txtQteProd = new TextField();
        txtQteProd.setPromptText("Unités produites");

        TextField txtDechets = new TextField();
        txtDechets.setPromptText("Déchets générés (kg)");

        TextField txtCout = new TextField();
        txtCout.setPromptText("Coût de fabrication (DT)");

        DatePicker dpDebut = new DatePicker(LocalDate.now());
        DatePicker dpFin = new DatePicker(LocalDate.now());

        Button btnLancer = new Button("Créer Lot de Production");
        btnLancer.getStyleClass().add("btn-primary");

        btnLancer.setOnAction(e -> {
            try {
                if (cmbProduit.getValue() == null || cmbMachine.getValue() == null) {
                    throw new IllegalArgumentException(
                            "Sélectionnez le produit fini et la machine."
                    );
                }

                double mp = ValidationUtils.parseDoubleStrictementPositif(
                        txtMpKg.getText(), "Figues consommées"
                );

                int qte = ValidationUtils.parseIntStrictementPositif(
                        txtQteProd.getText(), "Unités produites"
                );

                double dechets = ValidationUtils.parseDoublePositif(
                        txtDechets.getText(), "Déchets générés"
                );

                double cout = ValidationUtils.parseDoublePositif(
                        txtCout.getText(), "Coût de fabrication"
                );

                if (dpDebut.getValue() == null || dpFin.getValue() == null) {
                    throw new IllegalArgumentException(
                            "Renseignez les dates de début et de fin du lot."
                    );
                }

                if (dpFin.getValue().isBefore(dpDebut.getValue())) {
                    throw new IllegalArgumentException(
                            "La date de fin ne peut pas précéder la date de début."
                    );
                }

                prodService.creerLotProduction(
                        cmbProduit.getValue(),
                        cmbMachine.getValue(),
                        mp,
                        qte,
                        dechets,
                        cout,
                        dpDebut.getValue(),
                        dpFin.getValue()
                );

                txtMpKg.clear();
                txtQteProd.clear();
                txtDechets.clear();
                txtCout.clear();

                rafraichir();

                AlertUtils.info(
                        "Lot créé",
                        "Le lot de production a été créé : stocks et déchets mis à jour automatiquement."
                );

            } catch (IllegalArgumentException | IllegalStateException ex) {
                AlertUtils.erreur("Création impossible", ex.getMessage());
            }
        });

        TableColumn<LotProduction, Number> lId = new TableColumn<>("N° Lot");
        lId.setCellValueFactory(
                d -> new SimpleIntegerProperty(d.getValue().getId())
        );

        TableColumn<LotProduction, String> lProduit = new TableColumn<>("Produit");
        lProduit.setCellValueFactory(
                d -> new SimpleStringProperty(d.getValue().getNomProduit())
        );

        TableColumn<LotProduction, String> lMachine = new TableColumn<>("Machine");
        lMachine.setCellValueFactory(
                d -> new SimpleStringProperty(d.getValue().getNomMachine())
        );

        TableColumn<LotProduction, Number> lMp = new TableColumn<>("Figues (kg)");
        lMp.setCellValueFactory(
                d -> new SimpleDoubleProperty(d.getValue().getMatierePremiereKg())
        );

        TableColumn<LotProduction, Number> lQte = new TableColumn<>("Unités");
        lQte.setCellValueFactory(
                d -> new SimpleIntegerProperty(d.getValue().getQuantiteProduite())
        );

        TableColumn<LotProduction, Number> lDechets = new TableColumn<>("Déchets (kg)");
        lDechets.setCellValueFactory(
                d -> new SimpleDoubleProperty(d.getValue().getDechetsGeneresKg())
        );

        TableColumn<LotProduction, Number> lCout = new TableColumn<>("Coût (DT)");
        lCout.setCellValueFactory(
                d -> new SimpleDoubleProperty(d.getValue().getCoutProduction())
        );

        TableColumn<LotProduction, String> lDebut = new TableColumn<>("Début");
        lDebut.setCellValueFactory(
                d -> new SimpleStringProperty(d.getValue().getDateDebut().toString())
        );

        TableColumn<LotProduction, String> lFin = new TableColumn<>("Fin");
        lFin.setCellValueFactory(
                d -> new SimpleStringProperty(d.getValue().getDateFin().toString())
        );

        tableLots.getColumns().addAll(
                lId, lProduit, lMachine, lMp, lQte,
                lDechets, lCout, lDebut, lFin
        );

        tableLots.setColumnResizePolicy(TableView.CONSTRAINED_RESIZE_POLICY);
        tableLots.setPrefHeight(300);

        FlowPane formulaire = new FlowPane(
                10, 10,
                cmbProduit, cmbMachine, txtMpKg, txtQteProd,
                txtDechets, txtCout, dpDebut, dpFin, btnLancer
        );

        rafraichir();

        getChildren().addAll(titre, stockBanner, formulaire, tableLots);
    }

    private void rafraichir() {
        lblStock.setText(
                String.format(
                        "%.2f kg",
                        indusService.getStockMatieresPremieres().getQuantiteDisponibleKg()
                )
        );

        cmbProduit.setItems(
                FXCollections.observableArrayList(commService.listerProduits())
        );

        cmbMachine.setItems(
                FXCollections.observableArrayList(indusService.listerMachines())
        );

        tableLots.setItems(
                FXCollections.observableArrayList(prodService.listerLots())
        );
    }
}
