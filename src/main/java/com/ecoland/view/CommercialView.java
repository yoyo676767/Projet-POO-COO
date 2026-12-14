
package com.ecoland.view;

import com.ecoland.model.*;
import com.ecoland.model.enums.StatutLivraison;
import com.ecoland.service.CommercialService;
import com.ecoland.utils.AlertUtils;
import com.ecoland.utils.ValidationUtils;
import javafx.beans.property.SimpleDoubleProperty;
import javafx.beans.property.SimpleIntegerProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.geometry.Insets;
import javafx.scene.control.*;
import javafx.scene.layout.*;

public class CommercialView extends ScrollPane {

    private final CommercialService service = new CommercialService();

    private final TableView<ProduitFini> tableProduits = new TableView<>();
    private final TableView<Commande> tableCommandes = new TableView<>();
    private final TableView<Livraison> tableLivraisons = new TableView<>();
    private final TableView<PointDeVente> tablePdv = new TableView<>();

    private final ComboBox<ProduitFini> cmbProdCmd = new ComboBox<>();
    private final ComboBox<ProduitFini> cmbProdAppro = new ComboBox<>();

    public CommercialView() {
        setFitToWidth(true);

        VBox root = new VBox(16);
        root.setPadding(new Insets(20));

        Label titre = new Label(
                "Module D — Catalogue Produits, Commandes, Points de Vente & Livraisons"
        );
        titre.getStyleClass().add("page-title");

        // PRODUITS FINIS
        Label lblProduits = new Label("Catalogue des Produits Finis");
        lblProduits.getStyleClass().add("section-title");

        TextField txtRechercheP = new TextField();
        txtRechercheP.setPromptText("Rechercher un produit par nom ou catégorie...");

        txtRechercheP.textProperty().addListener((obs, o, n) ->
                tableProduits.setItems(
                        FXCollections.observableArrayList(service.rechercherProduits(n))
                )
        );

        TableColumn<ProduitFini, String> pNom = new TableColumn<>("Produit");
        pNom.setCellValueFactory(d ->
                new SimpleStringProperty(d.getValue().getNom()));

        TableColumn<ProduitFini, String> pCat = new TableColumn<>("Catégorie");
        pCat.setCellValueFactory(d ->
                new SimpleStringProperty(d.getValue().getNomCategorie()));

        TableColumn<ProduitFini, Number> pPrix = new TableColumn<>("Prix (DT)");
        pPrix.setCellValueFactory(d ->
                new SimpleDoubleProperty(d.getValue().getPrixUnitaire()));

        TableColumn<ProduitFini, Number> pStock = new TableColumn<>("Stock Disponible");
        pStock.setCellValueFactory(d ->
                new SimpleIntegerProperty(d.getValue().getStockDisponible()));

        tableProduits.getColumns().addAll(pNom, pCat, pPrix, pStock);
        tableProduits.setColumnResizePolicy(TableView.CONSTRAINED_RESIZE_POLICY);
        tableProduits.setPrefHeight(160);

        TextField txtNomP = new TextField();
        txtNomP.setPromptText("Nom du produit");

        ComboBox<CategorieProduit> cmbCat = new ComboBox<>(
                FXCollections.observableArrayList(service.listerCategories())
        );
        cmbCat.getSelectionModel().selectFirst();

        TextField txtPrixP = new TextField();
        txtPrixP.setPromptText("Prix unitaire (DT)");

        TextField txtStockP = new TextField();
        txtStockP.setPromptText("Stock initial");

        TextField txtDescP = new TextField();
        txtDescP.setPromptText("Description");

        tableProduits.getSelectionModel().selectedItemProperty().addListener(
                (obs, ancien, choisi) -> {
                    if (choisi != null) {
                        txtNomP.setText(choisi.getNom());
                        cmbCat.setValue(choisi.getCategorie());
                        txtPrixP.setText(String.valueOf(choisi.getPrixUnitaire()));
                        txtStockP.setText(String.valueOf(choisi.getStockDisponible()));
                        txtDescP.setText(choisi.getDescription());
                    }
                }
        );

        Button btnAjoutP = new Button("Ajouter Produit");
        btnAjoutP.getStyleClass().add("btn-primary");

        btnAjoutP.setOnAction(e -> {
            try {
                ValidationUtils.verifierNonVide(txtNomP.getText(), "Nom du produit");

                double prix = ValidationUtils.parseDoubleStrictementPositif(
                        txtPrixP.getText(), "Prix unitaire"
                );

                int stock = (int) ValidationUtils.parseDoublePositif(
                        txtStockP.getText(), "Stock initial"
                );

                service.ajouterProduit(
                        txtNomP.getText().trim(),
                        cmbCat.getValue(),
                        prix,
                        txtDescP.getText().trim(),
                        stock
                );

                txtNomP.clear();
                txtPrixP.clear();
                txtStockP.clear();
                txtDescP.clear();

                rafraichir();

            } catch (IllegalArgumentException ex) {
                AlertUtils.erreur("Saisie invalide", ex.getMessage());
            }
        });

        Button btnModifP = new Button("Modifier la sélection");
        btnModifP.getStyleClass().add("btn-secondary");

        btnModifP.setOnAction(e -> {
            try {
                ProduitFini cible = tableProduits.getSelectionModel().getSelectedItem();

                if (cible == null) {
                    throw new IllegalArgumentException(
                            "Sélectionnez un produit dans le tableau."
                    );
                }

                ValidationUtils.verifierNonVide(txtNomP.getText(), "Nom du produit");

                double prix = ValidationUtils.parseDoubleStrictementPositif(
                        txtPrixP.getText(), "Prix unitaire"
                );

                int stock = (int) ValidationUtils.parseDoublePositif(
                        txtStockP.getText(), "Stock"
                );

                service.modifierProduit(
                        cible,
                        txtNomP.getText().trim(),
                        cmbCat.getValue(),
                        prix,
                        txtDescP.getText().trim(),
                        stock
                );

                rafraichir();

            } catch (IllegalArgumentException ex) {
                AlertUtils.erreur("Saisie invalide", ex.getMessage());
            }
        });

        Button btnSuppP = new Button("Supprimer la sélection");
        btnSuppP.getStyleClass().add("btn-danger");

        btnSuppP.setOnAction(e -> {
            ProduitFini cible = tableProduits.getSelectionModel().getSelectedItem();

            if (cible == null) {
                AlertUtils.erreur(
                        "Sélection requise",
                        "Sélectionnez un produit dans le tableau."
                );
                return;
            }

            if (AlertUtils.confirmer(
                    "Confirmation",
                    "Supprimer le produit « " + cible.getNom() + " » ?"
            )) {
                service.supprimerProduit(cible);
                rafraichir();
            }
        });

        FlowPane formProduit = new FlowPane(
                10, 10, txtNomP, cmbCat, txtPrixP, txtStockP, txtDescP
        );

        FlowPane actionsProduit = new FlowPane(
                10, 10, btnAjoutP, btnModifP, btnSuppP
        );

        // COMMANDES
        Label lblCommandes = new Label("Commandes Clients & Points de Vente");
        lblCommandes.getStyleClass().add("section-title");

        TextField txtDest = new TextField();
        txtDest.setPromptText("Destinataire");

        TextField txtAdresseLiv = new TextField();
        txtAdresseLiv.setPromptText("Adresse de livraison");

        cmbProdCmd.setPromptText("Produit commandé");

        TextField txtQteCmd = new TextField();
        txtQteCmd.setPromptText("Quantité");

        CheckBox chkPayee = new CheckBox("Commande payée");

        Button btnCmd = new Button("Créer Commande + Livraison");
        btnCmd.getStyleClass().add("btn-primary");

        btnCmd.setOnAction(e -> {
            try {
                ValidationUtils.verifierNonVide(txtDest.getText(), "Destinataire");
                ValidationUtils.verifierNonVide(txtAdresseLiv.getText(), "Adresse de livraison");

                if (cmbProdCmd.getValue() == null) {
                    throw new IllegalArgumentException(
                            "Sélectionnez le produit commandé."
                    );
                }

                int qte = ValidationUtils.parseIntStrictementPositif(
                        txtQteCmd.getText(), "Quantité"
                );

                service.creerCommande(
                        txtDest.getText().trim(),
                        txtAdresseLiv.getText().trim(),
                        cmbProdCmd.getValue(),
                        qte,
                        chkPayee.isSelected()
                );

                txtDest.clear();
                txtAdresseLiv.clear();
                txtQteCmd.clear();
                chkPayee.setSelected(false);

                rafraichir();

                AlertUtils.info(
                        "Commande créée",
                        "La commande et sa livraison ont été enregistrées. Le stock a été mis à jour."
                );

            } catch (IllegalArgumentException | IllegalStateException ex) {
                AlertUtils.erreur("Commande impossible", ex.getMessage());
            }
        });

        TableColumn<Commande, Number> cId = new TableColumn<>("N°");
        cId.setCellValueFactory(d ->
                new SimpleIntegerProperty(d.getValue().getIdCommande()));

        TableColumn<Commande, String> cDest = new TableColumn<>("Destinataire");
        cDest.setCellValueFactory(d ->
                new SimpleStringProperty(d.getValue().getDestinataire()));

        TableColumn<Commande, String> cDate = new TableColumn<>("Date");
        cDate.setCellValueFactory(d ->
                new SimpleStringProperty(d.getValue().getDateCommande().toString()));

        TableColumn<Commande, String> cArticles = new TableColumn<>("Articles");
        cArticles.setCellValueFactory(d ->
                new SimpleStringProperty(d.getValue().getResumeArticles()));

        TableColumn<Commande, String> cTotal = new TableColumn<>("Total (DT)");
        cTotal.setCellValueFactory(d ->
                new SimpleStringProperty(
                        String.format("%.2f", d.getValue().calculerTotal())
                ));

        TableColumn<Commande, String> cPayee = new TableColumn<>("Payée");
        cPayee.setCellValueFactory(d ->
                new SimpleStringProperty(d.getValue().isEstPayee() ? "Oui" : "Non"));

        TableColumn<Commande, String> cStatut = new TableColumn<>("Livraison");
        cStatut.setCellValueFactory(d ->
                new SimpleStringProperty(d.getValue().getStatutLivraison().toString()));

        tableCommandes.getColumns().addAll(
                cId, cDest, cDate, cArticles, cTotal, cPayee, cStatut
        );

        tableCommandes.setColumnResizePolicy(TableView.CONSTRAINED_RESIZE_POLICY);
        tableCommandes.setPrefHeight(170);

        Button btnPayer = new Button("Marquer la commande payée");
        btnPayer.getStyleClass().add("btn-secondary");

        btnPayer.setOnAction(e -> {
            Commande cible = tableCommandes.getSelectionModel().getSelectedItem();

            if (cible == null) {
                AlertUtils.erreur(
                        "Sélection requise",
                        "Sélectionnez une commande dans le tableau."
                );
                return;
            }

            service.marquerCommandePayee(cible);
            rafraichir();
        });

        FlowPane formCommande = new FlowPane(
                10, 10, txtDest, txtAdresseLiv, cmbProdCmd,
                txtQteCmd, chkPayee, btnCmd
        );

        // LIVRAISONS
        Label lblLivraisons = new Label("Suivi des Livraisons");
        lblLivraisons.getStyleClass().add("section-title");

        TableColumn<Livraison, Number> lId = new TableColumn<>("N° Livraison");
        lId.setCellValueFactory(d ->
                new SimpleIntegerProperty(d.getValue().getIdLivraison()));

        TableColumn<Livraison, Number> lCmd = new TableColumn<>("N° Commande");
        lCmd.setCellValueFactory(d ->
                new SimpleIntegerProperty(d.getValue().getIdCommandeRef()));

        TableColumn<Livraison, String> lDest = new TableColumn<>("Destinataire");
        lDest.setCellValueFactory(d ->
                new SimpleStringProperty(d.getValue().getDestinataire()));

        TableColumn<Livraison, String> lAdresse = new TableColumn<>("Adresse");
        lAdresse.setCellValueFactory(d ->
                new SimpleStringProperty(d.getValue().getAdresse()));

        TableColumn<Livraison, String> lDate = new TableColumn<>("Date prévue");
        lDate.setCellValueFactory(d ->
                new SimpleStringProperty(d.getValue().getDatePrevue().toString()));

        TableColumn<Livraison, Number> lQte = new TableColumn<>("Quantité");
        lQte.setCellValueFactory(d ->
                new SimpleIntegerProperty(d.getValue().getQuantiteTotale()));

        TableColumn<Livraison, String> lStatut = new TableColumn<>("Statut");
        lStatut.setCellValueFactory(d ->
                new SimpleStringProperty(d.getValue().getStatut().toString()));

        tableLivraisons.getColumns().addAll(
                lId, lCmd, lDest, lAdresse, lDate, lQte, lStatut
        );

        tableLivraisons.setColumnResizePolicy(TableView.CONSTRAINED_RESIZE_POLICY);
        tableLivraisons.setPrefHeight(170);

        ComboBox<StatutLivraison> cmbStatut = new ComboBox<>(
                FXCollections.observableArrayList(StatutLivraison.values())
        );
        cmbStatut.getSelectionModel().selectFirst();

        Button btnStatut = new Button("Mettre à jour le statut");
        btnStatut.getStyleClass().add("btn-primary");

        btnStatut.setOnAction(e -> {
            Livraison cible = tableLivraisons.getSelectionModel().getSelectedItem();

            if (cible == null || cmbStatut.getValue() == null) {
                AlertUtils.erreur(
                        "Sélection requise",
                        "Sélectionnez une livraison et un statut."
                );
                return;
            }

            service.mettreAJourStatutLivraison(cible, cmbStatut.getValue());
            rafraichir();
        });

        FlowPane formStatut = new FlowPane(10, 10, cmbStatut, btnStatut);

        // POINTS DE VENTE
        Label lblPdv = new Label("Points de Vente Partenaires");
        lblPdv.getStyleClass().add("section-title");

        TableColumn<PointDeVente, String> vBoutique = new TableColumn<>("Boutique");
        vBoutique.setCellValueFactory(d ->
                new SimpleStringProperty(d.getValue().getNomBoutique()));

        TableColumn<PointDeVente, String> vResp = new TableColumn<>("Responsable");
        vResp.setCellValueFactory(d ->
                new SimpleStringProperty(d.getValue().getNom()));

        TableColumn<PointDeVente, String> vAdresse = new TableColumn<>("Adresse");
        vAdresse.setCellValueFactory(d ->
                new SimpleStringProperty(d.getValue().getAdresse()));

        TableColumn<PointDeVente, String> vTel = new TableColumn<>("Téléphone");
        vTel.setCellValueFactory(d ->
                new SimpleStringProperty(d.getValue().getTelephone()));

        TableColumn<PointDeVente, Number> vStock = new TableColumn<>("Unités approvisionnées");
        vStock.setCellValueFactory(d ->
                new SimpleIntegerProperty(d.getValue().getStockApprovisionne()));

        TableColumn<PointDeVente, Number> vCa = new TableColumn<>("Chiffre d'affaires (DT)");
        vCa.setCellValueFactory(d ->
                new SimpleDoubleProperty(d.getValue().getChiffreAffaires()));

        tablePdv.getColumns().addAll(
                vBoutique, vResp, vAdresse, vTel, vStock, vCa
        );

        tablePdv.setColumnResizePolicy(TableView.CONSTRAINED_RESIZE_POLICY);
        tablePdv.setPrefHeight(150);

        TextField txtBoutique = new TextField();
        txtBoutique.setPromptText("Nom de la boutique");

        TextField txtResp = new TextField();
        txtResp.setPromptText("Responsable");

        TextField txtEmailPdv = new TextField();
        txtEmailPdv.setPromptText("Email");

        TextField txtAdressePdv = new TextField();
        txtAdressePdv.setPromptText("Adresse");

        TextField txtTelPdv = new TextField();
        txtTelPdv.setPromptText("Téléphone");

        Button btnAjoutPdv = new Button("Ajouter Point de Vente");
        btnAjoutPdv.getStyleClass().add("btn-primary");

        btnAjoutPdv.setOnAction(e -> {
            try {
                ValidationUtils.verifierNonVide(txtBoutique.getText(), "Nom de la boutique");
                ValidationUtils.verifierNonVide(txtResp.getText(), "Responsable");
                ValidationUtils.verifierNonVide(txtEmailPdv.getText(), "Email");
                ValidationUtils.verifierNonVide(txtAdressePdv.getText(), "Adresse");
                ValidationUtils.verifierNonVide(txtTelPdv.getText(), "Téléphone");

                service.ajouterPointDeVente(
                        txtResp.getText().trim(),
                        "Homme",
                        txtEmailPdv.getText().trim(),
                        txtAdressePdv.getText().trim(),
                        txtTelPdv.getText().trim(),
                        txtBoutique.getText().trim()
                );

                txtBoutique.clear();
                txtResp.clear();
                txtEmailPdv.clear();
                txtAdressePdv.clear();
                txtTelPdv.clear();

                rafraichir();

            } catch (IllegalArgumentException ex) {
                AlertUtils.erreur("Saisie invalide", ex.getMessage());
            }
        });

        cmbProdAppro.setPromptText("Produit à livrer");

        TextField txtQteAppro = new TextField();
        txtQteAppro.setPromptText("Quantité");

        Button btnAppro = new Button("Approvisionner le point de vente");
        btnAppro.getStyleClass().add("btn-secondary");

        btnAppro.setOnAction(e -> {
            try {
                PointDeVente cible = tablePdv.getSelectionModel().getSelectedItem();

                if (cible == null) {
                    throw new IllegalArgumentException(
                            "Sélectionnez un point de vente dans le tableau."
                    );
                }

                if (cmbProdAppro.getValue() == null) {
                    throw new IllegalArgumentException(
                            "Sélectionnez le produit à livrer."
                    );
                }

                int qte = ValidationUtils.parseIntStrictementPositif(
                        txtQteAppro.getText(), "Quantité"
                );

                service.approvisionnerPointDeVente(
                        cible, cmbProdAppro.getValue(), qte
                );

                txtQteAppro.clear();
                rafraichir();

            } catch (IllegalArgumentException | IllegalStateException ex) {
                AlertUtils.erreur("Approvisionnement impossible", ex.getMessage());
            }
        });

        FlowPane formPdv = new FlowPane(
                10, 10, txtBoutique, txtResp, txtEmailPdv,
                txtAdressePdv, txtTelPdv, btnAjoutPdv
        );

        FlowPane formAppro = new FlowPane(
                10, 10, cmbProdAppro, txtQteAppro, btnAppro
        );

        rafraichir();

        root.getChildren().addAll(
                titre,
                lblProduits, txtRechercheP, tableProduits, formProduit, actionsProduit,
                lblCommandes, formCommande, tableCommandes, btnPayer,
                lblLivraisons, tableLivraisons, formStatut,
                lblPdv, tablePdv, formPdv, formAppro
        );

        setContent(root);
    }

    private void rafraichir() {
        tableProduits.setItems(
                FXCollections.observableArrayList(service.listerProduits())
        );

        tableCommandes.setItems(
                FXCollections.observableArrayList(service.listerCommandes())
        );

        tableLivraisons.setItems(
                FXCollections.observableArrayList(service.listerLivraisons())
        );

        tablePdv.setItems(
                FXCollections.observableArrayList(service.listerPointsDeVente())
        );

        cmbProdCmd.setItems(
                FXCollections.observableArrayList(service.listerProduits())
        );

        cmbProdAppro.setItems(
                FXCollections.observableArrayList(service.listerProduits())
        );
    }
}
