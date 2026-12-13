package com.ecoland.model.enums;
public enum EtatMachine {
OPERATIONNELLE("Opérationnelle"),
EN_MAINTENANCE("En maintenance"),
HORS_SERVICE("Hors service");
private final String libelle;
EtatMachine(String libelle) {
this.libelle = libelle;
}
@Override
public String toString() {
return libelle;
}
}
