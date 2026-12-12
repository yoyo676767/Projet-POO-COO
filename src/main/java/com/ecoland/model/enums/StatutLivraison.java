package com.ecoland.model.enums;
public enum StatutLivraison {
EN_ATTENTE("En attente"),
EN_COURS("En cours"),
LIVREE("Livrée");
private final String libelle;
StatutLivraison(String libelle) {
this.libelle = libelle;
}
@Override
public String toString() {
return libelle;
}
}
