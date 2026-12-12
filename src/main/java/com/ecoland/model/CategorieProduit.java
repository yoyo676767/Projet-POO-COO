package com.ecoland.model;
public class CategorieProduit {
private int idCategorie;
private String libelle;
public CategorieProduit(int idCategorie, String libelle) {
this.idCategorie = idCategorie;
this.libelle = libelle;
}
public int getIdCategorie() { return idCategorie; }
public String getLibelle() { return libelle; }
@Override
public String toString() {
return libelle;
}
}
