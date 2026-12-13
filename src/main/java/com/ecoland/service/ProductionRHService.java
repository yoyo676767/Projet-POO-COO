package com.ecoland.service;
import com.ecoland.model.*;
import com.ecoland.model.enums.EtatMachine;
import java.time.LocalDate;
import java.util.List;
import java.util.stream.Collectors;
public class ProductionRHService {
private final DataStore store = DataStore.getInstance();
public List<LotProduction> listerLots() {
return store.getLotsProduction();
}
public LotProduction creerLotProduction(ProduitFini produit, Machine machine, double mpUtiliseeKg,
int qteProduite, double dechetsKg, double coutProd,
LocalDate debut, LocalDate fin) {
if (machine.getEtat() != EtatMachine.OPERATIONNELLE) {
throw new IllegalStateException("La machine sélectionnée n'est pas opérationnelle (" +
machine.getEtat() + ").");
}
if (!store.getStockFigues().consommer(mpUtiliseeKg)) {
throw new IllegalStateException("Stock de figues insuffisant (" + store.getStockFigues(
).getQuantiteDisponibleKg() + " kg disponibles).");
}
int nextId = store.getLotsProduction().stream().mapToInt(LotProduction::getId).max().orElse(0) + 1;
LotProduction lot = new LotProduction(nextId, produit, machine, mpUtiliseeKg, qteProduite,
dechetsKg, coutProd, debut, fin);
store.getLotsProduction().add(lot);
// Mise à jour automatique du stock produit fini
produit.ajouterStock(qteProduite);
// Création automatique du lot de déchets générés
if (dechetsKg > 0) {
int nextDechetId = store.getDechets().stream().mapToInt(DechetProduction::getId).max().orElse(0)
+ 1;
store.getDechets().add(new DechetProduction(nextDechetId, "Résidus Lot #" + nextId + " (" +
produit.getNom() + ")",
dechetsKg, dechetsKg, 0.0, fin));
}
return lot;
}
public List<Ouvriere> listerOuvrieres() {
return store.getOuvrieres();
}
public List<Ouvriere> rechercherOuvrieres(String motCle) {
if (motCle == null || motCle.trim().isEmpty()) {
return listerOuvrieres();
}
String q = motCle.toLowerCase().trim();
return store.getOuvrieres().stream()
.filter(o -> o.getNom().toLowerCase().contains(q)
|| o.getPoste().toLowerCase().contains(q)
|| o.getMatricule().toLowerCase().contains(q))
.collect(Collectors.toList());
}
public void ajouterOuvriere(String nom, String genre, String matricule, String poste, double
tauxHoraire) {
if (tauxHoraire <= 0) {
throw new IllegalArgumentException("Le taux horaire doit être supérieur à 0.");
}
int nextId = store.getOuvrieres().stream().mapToInt(Ouvriere::getId).max().orElse(100) + 1;
String email = "ouvriere" + nextId + "@ecoland.tn";
store.getOuvrieres().add(new Ouvriere(nextId, nom, genre, email, "1234", matricule,
LocalDate.now(), poste, tauxHoraire));
}
public void ajouterHeures(Ouvriere ouvriere, double heures) {
if (heures <= 0) {
throw new IllegalArgumentException("Le nombre d'heures doit être supérieur à 0.");
}
ouvriere.ajouterHeures(heures);
}
public void payerOuvriere(Ouvriere ouvriere, double montant) {
if (montant <= 0) {
throw new IllegalArgumentException("Le montant du versement doit être supérieur à 0.");
}
if (montant > ouvriere.getSoldeRestant()) {
throw new IllegalArgumentException("Le montant dépasse le salaire restant à payer ("
+ String.format("%.2f", ouvriere.getSoldeRestant()) + " DT).");
}
ouvriere.enregistrerPaiement(montant);
}
public void supprimerOuvriere(Ouvriere ouvriere) {
store.getOuvrieres().remove(ouvriere);
}
}
  




