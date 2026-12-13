package com.ecoland.model;
import java.time.LocalDate;
public class LotProduction {
private int id;
private ProduitFini produitFabrique;
private Machine machineUtilisee;
private double matierePremiereKg;
private int quantiteProduite;
private double dechetsGeneresKg;
private double coutProduction;
private LocalDate dateDebut;
private LocalDate dateFin;
public LotProduction(int id, ProduitFini produitFabrique, Machine machineUtilisee,
double matierePremiereKg, int quantiteProduite,
double dechetsGeneresKg, double coutProduction,
LocalDate dateDebut, LocalDate dateFin) {
this.id = id;
this.produitFabrique = produitFabrique;
this.machineUtilisee = machineUtilisee;
this.matierePremiereKg = matierePremiereKg;
this.quantiteProduite = quantiteProduite;
this.dechetsGeneresKg = dechetsGeneresKg;
this.coutProduction = coutProduction;
this.dateDebut = dateDebut;
this.dateFin = dateFin;
}
public int getId() { return id; }
public ProduitFini getProduitFabrique() { return produitFabrique; }
public String getNomProduit() { return produitFabrique.getNom(); }
public Machine getMachineUtilisee() { return machineUtilisee; }
public String getNomMachine() { return machineUtilisee.getNom(); }
public double getMatierePremiereKg() { return matierePremiereKg; }
public int getQuantiteProduite() { return quantiteProduite; }
public double getDechetsGeneresKg() { return dechetsGeneresKg; }
public double getCoutProduction() { return coutProduction; }
public LocalDate getDateDebut() { return dateDebut; }
public LocalDate getDateFin() { return dateFin; }
}
