package com.ecoland.model;
import java.time.LocalDate;
public class ChargeUsine {
private int id;
private String typeCharge;
private String description;
private double montant;
private LocalDate date;
public ChargeUsine(int id, String typeCharge, String description, double montant, LocalDate date) {
this.id = id;
this.typeCharge = typeCharge;
this.description = description;
this.montant = montant;
this.date = date;
}
public int getId() { return id; }
public String getTypeCharge() { return typeCharge; }
public String getDescription() { return description; }
public double getMontant() { return montant; }
public LocalDate getDate() { return date; }
}
