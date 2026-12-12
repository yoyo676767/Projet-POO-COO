package com.ecoland.view;
import com.ecoland.MainApp;
import com.ecoland.model.Utilisateur;
import com.ecoland.service.AuthService;
import com.ecoland.utils.AlertUtils;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.*;
import javafx.scene.layout.VBox;
public class LoginView extends VBox {
private final AuthService authService = new AuthService();
public LoginView() {
        setAlignment(Pos.CENTER);
        setStyle("-fx-background-color: #1B4332;");
        VBox card = new VBox(14);
        card.setMaxWidth(420);
        card.setPadding(new Insets(32));
        card.getStyleClass().add("card");
        Label titre = new Label("ECOCITY — ECOLAND");
        titre.getStyleClass().add("page-title");
        Label sousTitre = new Label("Valorisation circulaire de la figue de Barbarie — Kesra & Fdhoul");
        sousTitre.setWrapText(true);
        sousTitre.setStyle("-fx-text-fill: #52796F;");
        TextField txtEmail = new TextField("admin@ecoland.tn");
        txtEmail.setPromptText("Adresse email professionnelle");
        PasswordField txtMdp = new PasswordField();
        txtMdp.setText("admin123");
        txtMdp.setPromptText("Mot de passe");
        ComboBox<String> cmbProfilRapide = new ComboBox<>();
        cmbProfilRapide.getItems().addAll(
"Administrateur (admin@ecoland.tn / admin123)",
"Resp. Agricole (agri@ecoland.tn / agri123)",
"Resp. Industrie (indus@ecoland.tn / indus123)",
"Resp. RH (rh@ecoland.tn / rh123)",
"Resp. Environnement (env@ecoland.tn / env123)",
"Resp. Commercial (comm@ecoland.tn / comm123)"
        );
        cmbProfilRapide.setPromptText("Sélection rapide de profil (Soutenance)");
        cmbProfilRapide.setMaxWidth(Double.MAX_VALUE);
        cmbProfilRapide.setOnAction(e -> {
            String sel = cmbProfilRapide.getValue();
if (sel != null) {
                String creds = sel.substring(sel.indexOf('(') + 1, sel.indexOf(')'));
                String[] parts = creds.split(" / ");
                txtEmail.setText(parts[0]);
                txtMdp.setText(parts[1]);
            }
        });
        Button btnConnexion = new Button("Se connecter");
        btnConnexion.getStyleClass().add("btn-primary");
        btnConnexion.setMaxWidth(Double.MAX_VALUE);
        btnConnexion.setDefaultButton(true);
        btnConnexion.setOnAction(e -> {
            String email = txtEmail.getText();
            String mdp = txtMdp.getText();
if (email == null || email.trim().isEmpty() || mdp == null || mdp.isEmpty()) {
                AlertUtils.erreur("Connexion", "Veuillez saisir votre adresse email et votre mot de passe.");
return;
            }
            Utilisateur utilisateur = authService.authentifier(email, mdp);
if (utilisateur == null) {
                AlertUtils.erreur("Connexion refusée", "Email ou mot de passe incorrect.");
return;
            }
            MainApp.afficherApplicationPrincipale();
        });
     card.getChildren().addAll(
                titre,
                sousTitre,
new Label("Adresse email"),
                txtEmail,
new Label("Mot de passe"),
                txtMdp,
                cmbProfilRapide,
                btnConnexion
        );
        getChildren().add(card);
    }
}
