package com.ecoland.model;
import java.time.LocalDate;
public class AmenagementRoute {
private int id;
private String zoneConcernee;
private double kmAmenages;
private double qteMateriauKg;
private LocalDate dateIntervention;
public AmenagementRoute(int id, String zoneConcernee, double kmAmenages,
double qteMateriauKg, LocalDate dateIntervention) {
this.id = id;
this.zoneConcernee = zoneConcernee;
this.kmAmenages = kmAmenages;
this.qteMateriauKg = qteMateriauKg;
this.dateIntervention = dateIntervention;
}
public int getId() { return id; }
public String getZoneConcernee() { return zoneConcernee; }
public void setZoneConcernee(String zoneConcernee) { this.zoneConcernee = zoneConcernee; }
public double getKmAmenages() { return kmAmenages; }
public void setKmAmenages(double kmAmenages) { this.kmAmenages = kmAmenages; }
public double getQteMateriauKg() { return qteMateriauKg; }
public void setQteMateriauKg(double qteMateriauKg) { this.qteMateriauKg = qteMateriauKg; }
public LocalDate getDateIntervention() { return dateIntervention; }
public void setDateIntervention(LocalDate dateIntervention) { this.dateIntervention = dateIntervention;
}
}
