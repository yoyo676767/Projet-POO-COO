package com.ecoland.view;
import com.ecoland.model.enums.StatutLivraison;
import com.ecoland.service.DashboardService;
import javafx.geometry.Insets;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.ScrollPane;
import javafx.scene.layout.*;
public class DashboardView extends ScrollPane {
private final DashboardService dash = new DashboardService();
public DashboardView() {
setFitToWidth(true);
VBox root = new VBox(16);
root.setPadding(new Insets(20));
HBox header = new HBox(12);
Label titre = new Label("Tableau de Bord Global — Impact Économique, Social & Environnemental");
titre.getStyleClass().add("page-title");
Button btnRefresh = new Button("Actualiser les Indicateurs");
btnRefresh.getStyleClass().add("btn-secondary");
btnRefresh.setOnAction(e -> setContent(construireContenu()));
header.getChildren().addAll(titre, btnRefresh);
root.getChildren().addAll(header, construireGridKPIs());
setContent(root);
}
private VBox construireContenu() {
VBox box = new VBox(16);
box.setPadding(new Insets(20));
Label titre = new Label("Tableau de Bord Global — Impact Économique, Social & Environnemental");
titre.getStyleClass().add("page-title");
box.getChildren().addAll(titre, construireGridKPIs());
return box;
}
private GridPane construireGridKPIs() {
GridPane grid = new GridPane();
grid.setHgap(14);
grid.setVgap(14);
for (int i = 0; i < 3; i++) {
ColumnConstraints colonne = new ColumnConstraints();
colonne.setPercentWidth(100.0 / 3.0);
grid.getColumnConstraints().add(colonne);
}
ajouterCarte(grid, 0, 0, "AGRICULTURE : QTÉ ACCEPTÉE",
String.format("%.1f kg (Livrée : %.1f kg)", dash.getTotalAccepteKg(), dash.getTotalLivreKg(
)));
ajouterCarte(grid, 1, 0, "FINANCES AGRICOLES : DÛ / PAYÉ",
String.format("%.2f DT dû | %.2f DT payé", dash.getTotalDuAgriculteurs(),
dash.getTotalPayeAgriculteurs()));
ajouterCarte(grid, 2, 0, "RESTE À PAYER AGRICULTEURS",
String.format("%.2f DT", dash.getResteAPayerAgriculteurs()));
ajouterCarte(grid, 0, 1, "STOCK MATIÈRES PREMIÈRES",
String.format("%.2f kg de figues", dash.getStockMatieresPremieresKg()));
ajouterCarte(grid, 1, 1, "PRODUCTION : UNITÉS & COÛTS",
String.format("%d unités | %.2f DT", dash.getTotalUnitesProduites(),
dash.getCoutTotalProduction()));
ajouterCarte(grid, 2, 1, "IMPACT SOCIAL : EMPLOI FÉMININ",
String.format("%d femme(s) sur %d ouvrière(s)", dash.getNombreFemmesEmployes(),
dash.getNombreOuvrieres()));
ajouterCarte(grid, 0, 2, "DÉCHETS : GÉNÉRÉS / VALORISÉS",
String.format("%.1f kg | %.1f kg", dash.getTotalDechetsGeneresKg(),
dash.getTotalDechetsValorisesKg()));
ajouterCarte(grid, 1, 2, "TAUX DE VALORISATION GLOBAL",
String.format("%.1f %%", dash.getTauxValorisationGlobal()));
ajouterCarte(grid, 2, 2, "ROUTES RURALES AMÉNAGÉES",
String.format("%.2f km | %.1f kg de matériau", dash.getTotalKmRoutesAmenages(),
dash.getTotalMateriauRoutierKg()));
  ajouterCarte(grid, 0, 3, "VENTES : COMMANDES & CA ENCAISSÉ",
String.format("%d commande(s) | %.2f DT", dash.getNombreCommandes(),
dash.getChiffreAffairesEncaisse()));
ajouterCarte(grid, 1, 3, "LIVRAISONS : ATTENTE / COURS / LIVRÉES",
String.format("%d | %d | %d",
dash.getNombreLivraisons(StatutLivraison.EN_ATTENTE),
dash.getNombreLivraisons(StatutLivraison.EN_COURS),
dash.getNombreLivraisons(StatutLivraison.LIVREE)));
ajouterCarte(grid, 2, 3, "DETTES EN COURS (AGRICULTEURS + OUVRIÈRES)",
String.format("%.2f DT", dash.getTotalDettesEnCours()));
ajouterCarte(grid, 0, 4, "VALEUR ÉCONOMIQUE VALORISÉE",
String.format("%.2f DT", dash.getValeurTotaleValorisee()));
ajouterCarte(grid, 1, 4, "CHARGES D'USINE",
String.format("%.2f DT", dash.getTotalChargesUsine()));
return grid;
}
private void ajouterCarte(GridPane grid, int colonne, int ligne, String titre, String valeur) {
VBox carte = new VBox(6);
carte.getStyleClass().add("card");
Label lblTitre = new Label(titre);
lblTitre.getStyleClass().add("kpi-title");
lblTitre.setWrapText(true);
Label lblValeur = new Label(valeur);
lblValeur.getStyleClass().add("kpi-value");
lblValeur.setWrapText(true);
carte.getChildren().addAll(lblTitre, lblValeur);
grid.add(carte, colonne, ligne);
GridPane.setHgrow(carte, Priority.ALWAYS);
}
}
