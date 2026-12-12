package com.ecoland.model;
import com.ecoland.model.enums.RoleUtilisateur;
import java.time.LocalDate;
public class Administrateur extends ActeurInterne {
    private int niveauAcces;
    public Administrateur(int id, String nom, String genre, String email, String motDePasse,
                          String matricule, LocalDate dateRecrutement, int niveauAcces) {
        super(id, nom, genre, email, motDePasse, matricule, dateRecrutement);
        this.niveauAcces = niveauAcces;
    }
    @Override
    public RoleUtilisateur getRole() {
        return RoleUtilisateur.ADMIN;
    }
    public int getNiveauAcces() { return niveauAcces; }
    public void setNiveauAcces(int niveauAcces) { this.niveauAcces = niveauAcces; }
}
