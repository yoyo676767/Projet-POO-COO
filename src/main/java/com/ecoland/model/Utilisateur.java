package com.ecoland.model;

import com.ecoland.model.enums.RoleUtilisateur;

public abstract class Utilisateur {
    protected int id;
    protected String nom;
    protected String genre;
    protected String email;
    protected String motDePasse;

    public Utilisateur(int id, String nom, String genre, String email, String motDePasse) {
        this.id = id;
        this.nom = nom;
        this.genre = genre;
        this.email = email;
        this.motDePasse = motDePasse;
    }

    public boolean seConnecter(String emailSaisi, String mdpSaisi) {
        return this.email.equalsIgnoreCase(emailSaisi.trim()) && this.motDePasse.equals(mdpSaisi);
    }

    public boolean isFemme() {
        return "Femme".equalsIgnoreCase(this.genre);
    }

    public abstract RoleUtilisateur getRole();

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public String getNom() { return nom; }
    public void setNom(String nom) { this.nom = nom; }
    public String getGenre() { return genre; }
    public void setGenre(String genre) { this.genre = genre; }
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
    public String getMotDePasse() { return motDePasse; }
    public void setMotDePasse(String motDePasse) { this.motDePasse = motDePasse; }

    @Override
    public String toString() {
        return nom + " (" + getRole() + ")";
    }
}
