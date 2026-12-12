package com.ecoland.model;
public class LigneCommande {
private ProduitFini produit;
private int quantite;
private double prixApplique;
public LigneCommande(ProduitFini produit, int quantite) {
this.produit = produit;
this.quantite = quantite;
this.prixApplique = produit.getPrixUnitaire();
}
public double calculerSousTotal() {
return quantite * prixApplique;
}
public ProduitFini getProduit() { return produit; }
public int getQuantite() { return quantite; }
public double getPrixApplique() { return prixApplique; }
}
