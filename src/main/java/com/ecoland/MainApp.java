package com.ecoland;
import com.ecoland.view.LoginView;
import com.ecoland.view.MainShellView;
import javafx.application.Application;
import javafx.scene.Scene;
import javafx.stage.Stage;
public class MainApp extends Application {
    private static Stage primaryStage;
    @Override
    public void start(Stage stage) {
        primaryStage = stage;
        primaryStage.setTitle("ECOCITY — ECOLAND | Plateforme de Gestion Circulaire (Kesra & Fdhoul)");
        primaryStage.setMinWidth(1150);
        primaryStage.setMinHeight(720);
        afficherConnexion();
        primaryStage.show();
    }
    public static void afficherConnexion() {
        Scene scene = new Scene(new LoginView(), 1150, 720);
        scene.getStylesheets().add(MainApp.class.getResource("/css/ecoland-theme.css").toExternalForm());
        primaryStage.setScene(scene);
    }
    public static void afficherApplicationPrincipale() {
        Scene scene = new Scene(new MainShellView(), 1260, 780);
        scene.getStylesheets().add(MainApp.class.getResource("/css/ecoland-theme.css").toExternalForm());
        primaryStage.setScene(scene);
    }
    public static void main(String[] args) {
        launch(args);
    }
}
