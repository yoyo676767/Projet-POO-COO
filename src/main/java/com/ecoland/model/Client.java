package com.ecoland.model;
public class Client extends PartenaireExterne {
private int pointsFidelite;
public Client(int id, String nom, String genre, String email, String motDePasse,

String adresse, String telephone) {

super(id, nom, genre, email, motDePasse, adresse, telephone);
this.pointsFidelite = 0;
}
public void ajouterPoints(int pts) {
if (pts > 0) {
this.pointsFidelite += pts;
}
}
public int getPointsFidelite() { return pointsFidelite; }
@Override
public String toString() {
return nom + " (Client)";
}
}
