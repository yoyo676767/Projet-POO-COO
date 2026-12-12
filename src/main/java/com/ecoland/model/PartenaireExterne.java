package com.ecoland.model;
import com.ecoland.model.enums.RoleUtilisateur;
public abstract class PartenaireExterne extends Utilisateur {
protected String adresse;
protected String telephone;
public PartenaireExterne(int id, String nom, String genre, String email, String
motDePasse,

String adresse, String telephone) {

super(id, nom, genre, email, motDePasse);
this.adresse = adresse;
this.telephone = telephone;
}
@Override
public RoleUtilisateur getRole() {
return RoleUtilisateur.PARTENAIRE;
}
public String getAdresse() { return adresse; }
public void setAdresse(String adresse) { this.adresse = adresse; }
public String getTelephone() { return telephone; }
public void setTelephone(String telephone) { this.telephone = telephone; }
}
