package com.ecoland.model;
import com.ecoland.model.interfaces.Valorisable;
import java.time.LocalDate;
public class RecolteLivraison implements Valorisable {
private int id;
private Agriculteur agriculteur;
private LocalDate date;
private String parcelle;
private double qteRecoltee;
private double qteLivree;
private double qteAcceptee;
private double prixKg;
public RecolteLivraison(int id, Agriculteur agriculteur, LocalDate date, String parcelle,
double qteRecoltee, double qteLivree, double qteAcceptee, double prixKg) {
this.id = id;
this.agriculteur = agriculteur;
this.date = date;
this.parcelle = parcelle;
this.qteRecoltee = qteRecoltee;
this.qteLivree = qteLivree;
this.qteAcceptee = qteAcceptee;
this.prixKg = prixKg;
}
@Override
public double calculerValeur() {
return qteAcceptee * prixKg;
}
@Override
public double getQuantiteKg() {
return qteAcceptee;
}
public int getId() { return id; }
public Agriculteur getAgriculteur() { return agriculteur; }
public String getNomAgriculteur() { return agriculteur.getNom(); }
public LocalDate getDate() { return date; }
public String getParcelle() { return parcelle; }
public double getQteRecoltee() { return qteRecoltee; }
public double getQteLivree() { return qteLivree; }
public double getQteAcceptee() { return qteAcceptee; }
public double getPrixKg() { return prixKg; }
}
