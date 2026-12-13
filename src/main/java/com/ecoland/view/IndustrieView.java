package com.ecoland.view;
import com.ecoland.model.ChargeUsine;
import com.ecoland.model.Machine;
import com.ecoland.model.enums.EtatMachine;
import com.ecoland.service.IndustrieService;
import com.ecoland.utils.AlertUtils;
import com.ecoland.utils.ValidationUtils;
import javafx.beans.property.SimpleDoubleProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.geometry.Insets;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import java.time.LocalDate;
public class IndustrieView extends ScrollPane {
private final IndustrieService service = new IndustrieService();
private final Label lblStockMP = new Label();
private final Label lblTotalCharges = new Label();
private final TableView<Machine> tableMachines = new TableView<>();
private final TableView<ChargeUsine> tableCharges = new TableView<>();
public IndustrieView() {
setFitToWidth(true);
VBox root = new VBox(16);
root.setPadding(new Insets(20));
Label titre = new Label("Module B1 — Ressources Industrielles, Machines & Stock Matières Premières");
titre.getStyleClass().add("page-title");
VBox stockBanner = new VBox(4, new Label("STOCK ACTUEL DE FIGUES DE BARBARIE (MATIÈRE PREMIÈRE)"),
lblStockMP);
stockBanner.getStyleClass().add("card");
lblStockMP.getStyleClass().add("kpi-value");
TextField txtApproKg = new TextField();
txtApproKg.setPromptText("Approvisionnement manuel (kg)");
Button btnAppro = new Button("Approvisionner le stock");
btnAppro.getStyleClass().add("btn-secondary");
btnAppro.setOnAction(e -> {
try {
double kg = ValidationUtils.parseDoubleStrictementPositif(txtApproKg.getText(), "Quantité (kg)");
service.approvisionnerStock(kg);
txtApproKg.clear();
rafraichir();
} catch (IllegalArgumentException ex) {
AlertUtils.erreur("Saisie invalide", ex.getMessage());
}
});
FlowPane formAppro = new FlowPane(10, 10, txtApproKg, btnAppro);
// PARC MACHINES
Label lblMach = new Label("Parc Machines & Équipements");
lblMach.getStyleClass().add("section-title");
TableColumn<Machine, String> mNom = new TableColumn<>("Machine");
mNom.setCellValueFactory(d -> new SimpleStringProperty(d.getValue().getNom()));
TableColumn<Machine, String> mType = new TableColumn<>("Type");
mType.setCellValueFactory(d -> new SimpleStringProperty(d.getValue().getTypeEquipement()));
TableColumn<Machine, Number> mCout = new TableColumn<>("Coût Acq. (DT)");
mCout.setCellValueFactory(d -> new SimpleDoubleProperty(d.getValue().getCoutAcquisition()));
TableColumn<Machine, String> mEtat = new TableColumn<>("État");
mEtat.setCellValueFactory(d -> new SimpleStringProperty(d.getValue().getEtat().toString()));
tableMachines.getColumns().addAll(mNom, mType, mCout, mEtat);
tableMachines.setColumnResizePolicy(TableView.CONSTRAINED_RESIZE_POLICY);
tableMachines.setPrefHeight(170);
TextField txtNomM = new TextField(); txtNomM.setPromptText("Nom machine");
TextField txtTypeM = new TextField(); txtTypeM.setPromptText("Type équipement");
TextField txtCoutM = new TextField(); txtCoutM.setPromptText("Coût d'acquisition (DT)");
DatePicker dpAcq = new DatePicker(LocalDate.now());
ComboBox<EtatMachine> cmbEtat = new ComboBox<>(FXCollections.observableArrayList(EtatMachine.values(
)));
cmbEtat.getSelectionModel().selectFirst();
tableMachines.getSelectionModel().selectedItemProperty().addListener((obs, ancien, choisie) -> {
if (choisie != null) {
txtNomM.setText(choisie.getNom());
txtTypeM.setText(choisie.getTypeEquipement());
txtCoutM.setText(String.valueOf(choisie.getCoutAcquisition()));
dpAcq.setValue(choisie.getDateAcquisition());
cmbEtat.setValue(choisie.getEtat());
}
});
Button btnAjoutM = new Button("Ajouter Machine");
btnAjoutM.getStyleClass().add("btn-primary");
btnAjoutM.setOnAction(e -> {
try {
ValidationUtils.verifierNonVide(txtNomM.getText(), "Nom machine");
ValidationUtils.verifierNonVide(txtTypeM.getText(), "Type équipement");
double cout = ValidationUtils.parseDoubleStrictementPositif(txtCoutM.getText(), "Coût d'acquisition");
if (dpAcq.getValue() == null || cmbEtat.getValue() == null) {
throw new IllegalArgumentException("Renseignez la date d'acquisition et l'état de la machine.");
}
service.ajouterMachine(txtNomM.getText().trim(), txtTypeM.getText().trim(), dpAcq.getValue(
), cout, cmbEtat.getValue());
txtNomM.clear();
txtTypeM.clear();
txtCoutM.clear();
rafraichir();
} catch (IllegalArgumentException ex) {
AlertUtils.erreur("Saisie invalide", ex.getMessage());
}
});
Button btnModifM = new Button("Modifier la sélection");
btnModifM.getStyleClass().add("btn-secondary");
btnModifM.setOnAction(e -> {
try {
Machine cible = tableMachines.getSelectionModel().getSelectedItem();
if (cible == null) {
throw new IllegalArgumentException("Sélectionnez une machine dans le tableau.");
}
ValidationUtils.verifierNonVide(txtNomM.getText(), "Nom machine");
ValidationUtils.verifierNonVide(txtTypeM.getText(), "Type équipement");
double cout = ValidationUtils.parseDoubleStrictementPositif(txtCoutM.getText(), "Coût d'acquisition");
service.modifierMachine(cible, txtNomM.getText().trim(), txtTypeM.getText().trim(), cout,
cmbEtat.getValue());
rafraichir();
} catch (IllegalArgumentException ex) {
AlertUtils.erreur("Saisie invalide", ex.getMessage());
}
});
Button btnSuppM = new Button("Supprimer la sélection");
btnSuppM.getStyleClass().add("btn-danger");
btnSuppM.setOnAction(e -> {
Machine cible = tableMachines.getSelectionModel().getSelectedItem();
if (cible == null) {
AlertUtils.erreur("Sélection requise", "Sélectionnez une machine dans le tableau.");
return;
}
if (AlertUtils.confirmer("Confirmation", "Supprimer la machine « " + cible.getNom() + " » ?")) {
service.supprimerMachine(cible);
rafraichir();
}
});
FlowPane formMachine = new FlowPane(10, 10, txtNomM, txtTypeM, txtCoutM, dpAcq, cmbEtat);
FlowPane actionsMachine = new FlowPane(10, 10, btnAjoutM, btnModifM, btnSuppM);
// CHARGES D'USINE
Label lblCharges = new Label("Charges d'Usine (énergie, eau, maintenance...)");
lblCharges.getStyleClass().add("section-title");
TableColumn<ChargeUsine, String> cDate = new TableColumn<>("Date");
cDate.setCellValueFactory(d -> new SimpleStringProperty(d.getValue().getDate().toString()));
TableColumn<ChargeUsine, String> cType = new TableColumn<>("Type");
cType.setCellValueFactory(d -> new SimpleStringProperty(d.getValue().getTypeCharge()));
TableColumn<ChargeUsine, String> cDesc = new TableColumn<>("Description");
cDesc.setCellValueFactory(d -> new SimpleStringProperty(d.getValue().getDescription()));
TableColumn<ChargeUsine, Number> cMontant = new TableColumn<>("Montant (DT)");
cMontant.setCellValueFactory(d -> new SimpleDoubleProperty(d.getValue().getMontant()));
tableCharges.getColumns().addAll(cDate, cType, cDesc, cMontant);
tableCharges.setColumnResizePolicy(TableView.CONSTRAINED_RESIZE_POLICY);
tableCharges.setPrefHeight(170);
TextField txtTypeC = new TextField(); txtTypeC.setPromptText("Type de charge");
TextField txtDescC = new TextField(); txtDescC.setPromptText("Description");
TextField txtMontantC = new TextField(); txtMontantC.setPromptText("Montant (DT)");
DatePicker dpCharge = new DatePicker(LocalDate.now());
Button btnAjoutC = new Button("Ajouter Charge");
btnAjoutC.getStyleClass().add("btn-primary");
btnAjoutC.setOnAction(e -> {
try {
ValidationUtils.verifierNonVide(txtTypeC.getText(), "Type de charge");
ValidationUtils.verifierNonVide(txtDescC.getText(), "Description");
double montant = ValidationUtils.parseDoubleStrictementPositif(txtMontantC.getText(),
"Montant");
if (dpCharge.getValue() == null) {
throw new IllegalArgumentException("Sélectionnez la date de la charge.");
}
service.ajouterCharge(txtTypeC.getText().trim(), txtDescC.getText().trim(), montant,
dpCharge.getValue());
txtTypeC.clear();
txtDescC.clear();
txtMontantC.clear();
rafraichir();
} catch (IllegalArgumentException ex) {
AlertUtils.erreur("Saisie invalide", ex.getMessage());
}
});
Button btnSuppC = new Button("Supprimer la charge sélectionnée");
btnSuppC.getStyleClass().add("btn-danger");
btnSuppC.setOnAction(e -> {
ChargeUsine cible = tableCharges.getSelectionModel().getSelectedItem();
if (cible == null) {
AlertUtils.erreur("Sélection requise", "Sélectionnez une charge dans le tableau.");
return;
}
service.supprimerCharge(cible);
rafraichir();
});
FlowPane formCharge = new FlowPane(10, 10, txtTypeC, txtDescC, txtMontantC, dpCharge, btnAjoutC,
btnSuppC);
rafraichir();
root.getChildren().addAll(titre, stockBanner, formAppro, lblMach, tableMachines, formMachine,
actionsMachine,
lblCharges, tableCharges, formCharge, lblTotalCharges);
setContent(root);
}
private void rafraichir() {
lblStockMP.setText(String.format("%.2f kg", service.getStockMatieresPremieres(
).getQuantiteDisponibleKg()));
lblTotalCharges.setText(String.format("Total des charges d'usine : %.2f DT",
service.getTotalCharges()));
tableMachines.setItems(FXCollections.observableArrayList(service.listerMachines()));
tableCharges.setItems(FXCollections.observableArrayList(service.listerCharges()));
}
}
