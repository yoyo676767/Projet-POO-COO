package com.ecoland.view;
import com.ecoland.model.ResponsableModule;
import com.ecoland.model.Utilisateur;
import com.ecoland.model.enums.RoleUtilisateur;
import com.ecoland.service.AuthService;
import com.ecoland.utils.AlertUtils;
import com.ecoland.utils.ValidationUtils;
import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.geometry.Insets;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import java.time.LocalDate;
public class ComptesView extends VBox {
private final AuthService authService = new AuthService();
private final TableView<Utilisateur> table = new TableView<>();
public ComptesView() {
        setSpacing(14);
        setPadding(new Insets(20));
        Label titre = new Label("Administration des Comptes & Rôles");
        titre.getStyleClass().add("page-title");
        TableColumn<Utilisateur, String> colNom = new TableColumn<>("Nom complet");
        colNom.setCellValueFactory(d -> new SimpleStringProperty(d.getValue().getNom()));
        TableColumn<Utilisateur, String> colEmail = new TableColumn<>("Email");
        colEmail.setCellValueFactory(d -> new SimpleStringProperty(d.getValue().getEmail()));
        TableColumn<Utilisateur, String> colRole = new TableColumn<>("Rôle");
        colRole.setCellValueFactory(d -> new SimpleStringProperty(d.getValue().getRole().toString()));
        table.getColumns().addAll(colNom, colEmail, colRole);
        table.setColumnResizePolicy(TableView.CONSTRAINED_RESIZE_POLICY);
        table.setPrefHeight(320);
        rafraichir();
        TextField txtNom = new TextField();
        txtNom.setPromptText("Nom complet");
        TextField txtEmail = new TextField();
        txtEmail.setPromptText("Email");
        PasswordField txtMdp = new PasswordField();
        txtMdp.setPromptText("Mot de passe");
        ComboBox<String> cmbGenre = new ComboBox<>(FXCollections.observableArrayList("Homme", "Femme"));
        cmbGenre.getSelectionModel().selectFirst();
        ComboBox<RoleUtilisateur> cmbRole = new ComboBox<>(FXCollections.observableArrayList(
                RoleUtilisateur.RESP_AGRICOLE,
                RoleUtilisateur.RESP_PRODUCTION,
                RoleUtilisateur.RESP_RH,
                RoleUtilisateur.RESP_ENVIRONNEMENT,
                RoleUtilisateur.RESP_COMMERCIAL
        ));
        cmbRole.setPromptText("Rôle module");
        Button btnAjouter = new Button("Ajouter Responsable");
        btnAjouter.getStyleClass().add("btn-primary");
        btnAjouter.setOnAction(e -> {
try {
                ValidationUtils.verifierNonVide(txtNom.getText(), "Nom complet");
                ValidationUtils.verifierNonVide(txtEmail.getText(), "Email");
                ValidationUtils.verifierNonVide(txtMdp.getText(), "Mot de passe");
if (cmbRole.getValue() == null) {
throw new IllegalArgumentException("Sélectionnez le rôle du responsable.");
                }
                String email = txtEmail.getText().trim();
if (!email.contains("@")) {
throw new IllegalArgumentException("L'adresse email saisie est invalide.");
                }
for (Utilisateur existant : authService.listerUtilisateurs()) {
if (existant.getEmail().equalsIgnoreCase(email)) {
throw new IllegalArgumentException("Un compte existe déjà avec cet email.");
                    }
                }
int nextId = authService.listerUtilisateurs().stream()
                        .mapToInt(Utilisateur::getId).max().orElse(0) + 1;
                authService.ajouterUtilisateur(new ResponsableModule(
                        nextId, txtNom.getText().trim(), cmbGenre.getValue(), email, txtMdp.getText(),
                   String.format("RSP-%02d", nextId), LocalDate.now(), cmbRole.getValue()));
                txtNom.clear();
                txtEmail.clear();
                txtMdp.clear();
                cmbRole.getSelectionModel().clearSelection();
                rafraichir();
                AlertUtils.info("Compte créé", "Le compte responsable a été ajouté avec succès.");
            } catch (IllegalArgumentException ex) {
                AlertUtils.erreur("Saisie invalide", ex.getMessage());
            }
        });
        Button btnSupprimer = new Button("Supprimer le compte sélectionné");
        btnSupprimer.getStyleClass().add("btn-danger");
        btnSupprimer.setOnAction(e -> {
            Utilisateur cible = table.getSelectionModel().getSelectedItem();
            if (cible == null) {
                AlertUtils.erreur("Sélection requise", "Sélectionnez un compte dans le tableau.");
                return;
            }
            Utilisateur courant = authService.getUtilisateurConnecte();
            if (courant != null && courant.getId() == cible.getId()) {
                AlertUtils.erreur("Action impossible", "Vous ne pouvez pas supprimer votre propre compte.");
                return;
            }
            if (AlertUtils.confirmer("Confirmation", "Supprimer le compte de " + cible.getNom() + " ?")) {
                authService.supprimerUtilisateur(cible);
                rafraichir();
            }
        });
        FlowPane formulaire = new FlowPane(10, 10, txtNom, txtEmail, txtMdp, cmbGenre, cmbRole, btnAjouter, 
              btnSupprimer);
        getChildren().addAll(titre, table, formulaire);
    }
    private void rafraichir() {
        table.setItems(FXCollections.observableArrayList(authService.listerUtilisateurs()));
    }
}
