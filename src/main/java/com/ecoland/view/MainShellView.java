package com.ecoland.view;
import com.ecoland.MainApp;
import com.ecoland.model.Utilisateur;
import com.ecoland.model.enums.RoleUtilisateur;
import com.ecoland.service.AuthService;
import javafx.geometry.Insets;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.Separator;
import javafx.scene.layout.*;
public class MainShellView extends BorderPane {
private final AuthService authService = new AuthService();
public MainShellView() {
        Utilisateur user = authService.getUtilisateurConnecte();
        RoleUtilisateur role = user.getRole();
        VBox sidebar = new VBox(8);
        sidebar.setPrefWidth(245);
        sidebar.getStyleClass().add("sidebar");
        Label logo = new Label("ECOCITY — ECOLAND");
        logo.getStyleClass().add("sidebar-title");
        Label userInfo = new Label(user.getNom() + "\n" + role);
        userInfo.getStyleClass().add("sidebar-subtitle");
        sidebar.getChildren().addAll(logo, userInfo, new Separator());
        Button boutonDashboard = ajouterBoutonNav(sidebar, "Tableau de bord", () -> setCenter(new DashboardView()));
        boutonDashboard.getStyleClass().add("nav-btn-active");
if (role == RoleUtilisateur.ADMIN || role == RoleUtilisateur.RESP_AGRICOLE) {
            ajouterBoutonNav(sidebar, "Agriculture & Récoltes", () -> setCenter(new AgricultureView()));
        }
if (role == RoleUtilisateur.ADMIN || role == RoleUtilisateur.RESP_PRODUCTION) {
            ajouterBoutonNav(sidebar, "Machines, Stocks & Charges", () -> setCenter(new IndustrieView()));
            ajouterBoutonNav(sidebar, "Lots de Production", () -> setCenter(new ProductionView()));
        }
if (role == RoleUtilisateur.ADMIN || role == RoleUtilisateur.RESP_RH) {
            ajouterBoutonNav(sidebar, "Ouvrières & Salaires", () -> setCenter(new RHView()));
        }
if (role == RoleUtilisateur.ADMIN || role == RoleUtilisateur.RESP_ENVIRONNEMENT) {
            ajouterBoutonNav(sidebar, "Déchets & Routes", () -> setCenter(new EnvironnementView()));
        }
if (role == RoleUtilisateur.ADMIN || role == RoleUtilisateur.RESP_COMMERCIAL) {
            ajouterBoutonNav(sidebar, "Commercial & Livraisons", () -> setCenter(new CommercialView()));
        }
if (role == RoleUtilisateur.ADMIN) {
            ajouterBoutonNav(sidebar, "Comptes & Rôles", () -> setCenter(new ComptesView()));
        }
        Region espaceur = new Region();
        VBox.setVgrow(espaceur, Priority.ALWAYS);
        Button btnDeconnexion = new Button("Se déconnecter");
        btnDeconnexion.getStyleClass().add("btn-danger");
        btnDeconnexion.setMaxWidth(Double.MAX_VALUE);
        VBox.setMargin(btnDeconnexion, new Insets(8, 0, 0, 0));
        btnDeconnexion.setOnAction(e -> {
            authService.deconnecter();
            MainApp.afficherConnexion();
        });
        sidebar.getChildren().addAll(espaceur, new Separator(), btnDeconnexion);
        setLeft(sidebar);
        setCenter(new DashboardView());
    }
private Button ajouterBoutonNav(VBox sidebar, String texte, Runnable action) {
        Button bouton = new Button(texte);
        bouton.getStyleClass().add("nav-btn");
        bouton.setMaxWidth(Double.MAX_VALUE);
        bouton.setOnAction(e -> {
for (javafx.scene.Node noeud : sidebar.getChildren()) {
  if (noeud instanceof Button) {
                    noeud.getStyleClass().remove("nav-btn-active");
                }
            }
            bouton.getStyleClass().add("nav-btn-active");
            action.run();
        });
        sidebar.getChildren().add(bouton);
return bouton;
    }
}
