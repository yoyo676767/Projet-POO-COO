package com.ecoland.model;
import com.ecoland.model.enums.RoleUtilisateur;
import com.ecoland.model.interfaces.Payable;
import java.time.LocalDate;
public class Ouvriere extends ActeurInterne implements Payable {
private String poste;
private double tauxHoraire;
private double heuresTravaillees;
private double totalPaye;
public Ouvriere(int id, String nom, String genre, String email, String motDePasse,
String matricule, LocalDate dateRecrutement, String poste, double tauxHoraire) {
super(id, nom, genre, email, motDePasse, matricule, dateRecrutement);
this.poste = poste;
this.tauxHoraire = tauxHoraire;
this.heuresTravaillees = 0.0;
this.totalPaye = 0.0;
}
public void ajouterHeures(double heures) {
if (heures > 0) {
this.heuresTravaillees += heures;
}
}
@Override
public double calculerMontantDu() {
return this.heuresTravaillees * this.tauxHoraire;
}
@Override
public void enregistrerPaiement(double montant) {
if (montant > 0) {
this.totalPaye += montant;
}
}
@Override
public double getSoldeRestant() {
return Math.max(0.0, calculerMontantDu() - this.totalPaye);
}
@Override
public RoleUtilisateur getRole() {
return RoleUtilisateur.RESP_PRODUCTION;
}
public String getPoste() { return poste; }
public void setPoste(String poste) { this.poste = poste; }
public double getTauxHoraire() { return tauxHoraire; }
public void setTauxHoraire(double tauxHoraire) { this.tauxHoraire = tauxHoraire; }
public double getHeuresTravaillees() { return heuresTravaillees; }
public double getTotalPaye() { return totalPaye; }
@Override
public String toString() {
return nom + " (" + poste + ")";
}
}
