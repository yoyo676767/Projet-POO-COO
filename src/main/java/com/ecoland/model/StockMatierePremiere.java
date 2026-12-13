package com.ecoland.model;
public class StockMatierePremiere {
private String designation;
private double quantiteDisponibleKg;
public StockMatierePremiere(String designation, double quantiteInitialeKg) {
this.designation = designation;
this.quantiteDisponibleKg = Math.max(0.0, quantiteInitialeKg);
}
public void approvisionner(double kg) {
if (kg > 0) {
this.quantiteDisponibleKg += kg;
}
}
public boolean consommer(double kg) {
if (kg > 0 && this.quantiteDisponibleKg >= kg) {
this.quantiteDisponibleKg -= kg;
return true;
}
return false;
}
public String getDesignation() { return designation; }
public double getQuantiteDisponibleKg() { return quantiteDisponibleKg; }
}
