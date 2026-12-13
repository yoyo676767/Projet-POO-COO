package com.ecoland.model;
import com.ecoland.model.interfaces.Valorisable;
import java.time.LocalDate;
public class DechetProduction implements Valorisable {
private int id;
private String typeDechet;
private double qteGenereeKg;
private double qteRecupereeKg;
private double qteValoriseeKg;
private LocalDate date;
public DechetProduction(int id, String typeDechet, double qteGenereeKg,
double qteRecupereeKg, double qteValoriseeKg, LocalDate date) {
this.id = id;
this.typeDechet = typeDechet;
this.qteGenereeKg = qteGenereeKg;
this.qteRecupereeKg = qteRecupereeKg;
this.qteValoriseeKg = qteValoriseeKg;
this.date = date;
}
public double calculerTauxValorisation() {
return qteGenereeKg <= 0 ? 0.0 : (qteValoriseeKg / qteGenereeKg) * 100.0;
}
@Override
public double calculerValeur() {
return qteValoriseeKg * 0.45;
}
@Override
public double getQuantiteKg() {
return qteValoriseeKg;
}
public int getId() { return id; }
public String getTypeDechet() { return typeDechet; }
public double getQteGenereeKg() { return qteGenereeKg; }
public double getQteRecupereeKg() { return qteRecupereeKg; }
public void setQteRecupereeKg(double qteRecupereeKg) { this.qteRecupereeKg = qteRecupereeKg; }
public double getQteValoriseeKg() { return qteValoriseeKg; }
public void setQteValoriseeKg(double qteValoriseeKg) { this.qteValoriseeKg = qteValoriseeKg; }
public LocalDate getDate() { return date; }
}
