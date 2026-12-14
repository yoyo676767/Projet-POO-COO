package com.ecoland.model;
import com.ecoland.model.interfaces.Payable;
public class Agriculteur extends PartenaireExterne implements Payable {
private String origine;
private double totalDu;
private double totalPaye;
public Agriculteur(int id, String nom, String genre, String email, String motDePasse,
String adresse, String telephone, String origine) {
super(id, nom, genre, email, motDePasse, adresse, telephone);
this.origine = origine;
this.totalDu = 0.0;
this.totalPaye = 0.0;
}
public void ajouterCreance(double montant) {
if (montant > 0) {
this.totalDu += montant;
}
}
@Override
public double calculerMontantDu() {
return this.totalDu;
}
@Override
public void enregistrerPaiement(double montant) {
if (montant > 0) {
this.totalPaye += montant;
}
}
@Override
public double getSoldeRestant() {
return Math.max(0.0, this.totalDu - this.totalPaye);
}
public String getOrigine() { return origine; }
public void setOrigine(String origine) { this.origine = origine; }
public double getTotalDu() { return totalDu; }
public double getTotalPaye() { return totalPaye; }
@Override
public String toString() {
return nom + " (" + origine + ")";
}
}
