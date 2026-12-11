package com.ecoland.model.enums;

public enum RoleUtilisateur {
    ADMIN("Administrateur"),
    RESP_AGRICOLE("Responsable Agricole"),
    RESP_PRODUCTION("Responsable Production"),
    RESP_RH("Responsable RH"),
    RESP_ENVIRONNEMENT("Responsable Environnement"),
    RESP_COMMERCIAL("Responsable Commercial"),
    PARTENAIRE("Partenaire Externe");

    private final String libelle;

    RoleUtilisateur(String libelle) {
        this.libelle = libelle;
    }

    @Override
    public String toString() {
        return libelle;
    }
}
