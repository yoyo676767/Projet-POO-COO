package com.ecoland.utils;
import javafx.scene.control.Alert;
import javafx.scene.control.ButtonType;
import java.util.Optional;
public class AlertUtils {
public static void erreur(String titre, String message) {
Alert alert = new Alert(Alert.AlertType.ERROR);
alert.setTitle(titre);
alert.setHeaderText(null);
alert.setContentText(message);
alert.showAndWait();
}
public static void info(String titre, String message) {
Alert alert = new Alert(Alert.AlertType.INFORMATION);
alert.setTitle(titre);
alert.setHeaderText(null);
alert.setContentText(message);
alert.showAndWait();
}
public static boolean confirmer(String titre, String message) {
Alert alert = new Alert(Alert.AlertType.CONFIRMATION);
alert.setTitle(titre);
alert.setHeaderText(null);
alert.setContentText(message);
Optional<ButtonType> res = alert.showAndWait();
return res.isPresent() && res.get() == ButtonType.OK;
}
}
