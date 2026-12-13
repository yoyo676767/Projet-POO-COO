package com.ecoland.service;
import com.ecoland.model.ChargeUsine;
import com.ecoland.model.Machine;
import com.ecoland.model.StockMatierePremiere;
import com.ecoland.model.enums.EtatMachine;
import java.time.LocalDate;
import java.util.List;
import java.util.stream.Collectors;
public class IndustrieService {
private final DataStore store = DataStore.getInstance();
public StockMatierePremiere getStockMatieresPremieres() {
return store.getStockFigues();
}
public void approvisionnerStock(double kg) {
if (kg <= 0) {
throw new IllegalArgumentException("La quantité d'approvisionnement doit être supérieure à 0.");
}
store.getStockFigues().approvisionner(kg);
}
public List<Machine> listerMachines() {
return store.getMachines();
}
public List<Machine> rechercherMachines(String motCle) {
if (motCle == null || motCle.trim().isEmpty()) {
return listerMachines();
}
String q = motCle.toLowerCase().trim();
return store.getMachines().stream()
.filter(m -> m.getNom().toLowerCase().contains(q)
|| m.getTypeEquipement().toLowerCase().contains(q)
|| m.getEtat().toString().toLowerCase().contains(q))
.collect(Collectors.toList());
}
public void ajouterMachine(String nom, String type, LocalDate dateAcq, double cout, EtatMachine etat) {
int nextId = store.getMachines().stream().mapToInt(Machine::getId).max().orElse(0) + 1;
store.getMachines().add(new Machine(nextId, nom, type, dateAcq, cout, etat));
}
public void modifierMachine(Machine m, String nom, String type, double cout, EtatMachine etat) {
m.setNom(nom);
m.setTypeEquipement(type);
m.setCoutAcquisition(cout);
m.setEtat(etat);
}
public void supprimerMachine(Machine m) {
store.getMachines().remove(m);
}
public List<ChargeUsine> listerCharges() {
return store.getCharges();
}
public void ajouterCharge(String type, String description, double montant, LocalDate date) {
if (montant <= 0) {
throw new IllegalArgumentException("Le montant de la charge doit être supérieur à 0.");
}
int nextId = store.getCharges().stream().mapToInt(ChargeUsine::getId).max().orElse(0) + 1;
store.getCharges().add(new ChargeUsine(nextId, type, description, montant, date));
}
public void supprimerCharge(ChargeUsine c) {
store.getCharges().remove(c);
}
public double getTotalCharges() {
return store.getCharges().stream().mapToDouble(ChargeUsine::getMontant).sum();
}
}
