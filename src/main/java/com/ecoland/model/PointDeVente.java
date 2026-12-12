package com.ecoland.model;
public class PointDeVente extends PartenaireExterne {
private String nomBoutique;
private int stockApprovisionne;
private double chiffreAffaires;
public PointDeVente(int id, String responsable, String genre, String email, String
motDePasse,

String adresse, String telephone, String nomBoutique) {
super(id, responsable, genre, email, motDePasse, adresse, telephone);
this.nomBoutique = nomBoutique;
this.stockApprovisionne = 0;
this.chiffreAffaires = 0.0;
}
public void approvisionner(int qte, double montant) {
this.stockApprovisionne += qte;
this.chiffreAffaires += montant;
}
public String getNomBoutique() { return nomBoutique; }
public void setNomBoutique(String nomBoutique) { this.nomBoutique = nomBoutique; }
public int getStockApprovisionne() { return stockApprovisionne; }
public double getChiffreAffaires() { return chiffreAffaires; }
@Override
public String toString() {
return nomBoutique + " (" + adresse + ")";
}
}
