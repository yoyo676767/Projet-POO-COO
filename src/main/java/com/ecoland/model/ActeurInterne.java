package com.ecoland.model;
import java.time.LocalDate;
public abstract class ActeurInterne extends Utilisateur {
    protected String matricule;
    protected LocalDate dateRecrutement;
    public ActeurInterne(int id, String nom, String genre, String email, String motDePasse,
                         String matricule, LocalDate dateRecrutement) {
        super(id, nom, genre, email, motDePasse);
        this.matricule = matricule;
        this.dateRecrutement = dateRecrutement;
    }
    public String getMatricule() { return matricule; }
    public void setMatricule(String matricule) { this.matricule = matricule; }
    public LocalDate getDateRecrutement() { return dateRecrutement; }
    public void setDateRecrutement(LocalDate dateRecrutement) { this.dateRecrutement = 
dateRecrutement; }
}
