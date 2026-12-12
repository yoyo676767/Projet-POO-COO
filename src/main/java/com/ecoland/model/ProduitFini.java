package com.ecoland.model;
public class ProduitFini {
private int id;
private String nom;
private CategorieProduit categorie;
private double prixUnitaire;
private String description;
private int stockDisponible;
public ProduitFini(int id, String nom, CategorieProduit categorie, double prixUnitaire,

String description, int stockDisponible) {

this.id = id;
this.nom = nom;
this.categorie = categorie;
this.prixUnitaire = prixUnitaire;
this.description = description;
this.stockDisponible = Math.max(0, stockDisponible);
}
public void ajouterStock(int qte) {
if (qte > 0) {
this.stockDisponible += qte;
}
}
public boolean retirerStock(int qte) {
if (qte > 0 && this.stockDisponible >= qte) {
this.stockDisponible -= qte;
return true;
}
return false;
}
public int getId() { return id; }
public String getNom() { return nom; }
public void setNom(String nom) { this.nom = nom; }
public CategorieProduit getCategorie() { return categorie; }
public void setCategorie(CategorieProduit categorie) { this.categorie = categorie; }
public String getNomCategorie() { return categorie != null ? categorie.getLibelle() :
"Général"; }
public double getPrixUnitaire() { return prixUnitaire; }
public void setPrixUnitaire(double prixUnitaire) { this.prixUnitaire = prixUnitaire; }
public String getDescription() { return description; }
public void setDescription(String description) { this.description = description; }
public int getStockDisponible() { return stockDisponible; }
public void setStockDisponible(int stockDisponible) { this.stockDisponible =
stockDisponible; }
@Override
public String toString() {
return nom + " (" + prixUnitaire + " DT | Stock: " + stockDisponible + ")";
}
}
