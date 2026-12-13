package com.ecoland.model;
import com.ecoland.model.enums.EtatMachine;
import java.time.LocalDate;
public class Machine {
private int id;
private String nom;
private String typeEquipement;
private LocalDate dateAcquisition;
private double coutAcquisition;
private EtatMachine etat;
public Machine(int id, String nom, String typeEquipement, LocalDate dateAcquisition,
double coutAcquisition, EtatMachine etat) {
this.id = id;
this.nom = nom;
this.typeEquipement = typeEquipement;
this.dateAcquisition = dateAcquisition;
this.coutAcquisition = coutAcquisition;
this.etat = etat;
}
public int getId() { return id; }
public String getNom() { return nom; }
public void setNom(String nom) { this.nom = nom; }
public String getTypeEquipement() { return typeEquipement; }
public void setTypeEquipement(String typeEquipement) { this.typeEquipement = typeEquipement; }
public LocalDate getDateAcquisition() { return dateAcquisition; }
public void setDateAcquisition(LocalDate dateAcquisition) { this.dateAcquisition = dateAcquisition; }
public double getCoutAcquisition() { return coutAcquisition; }
public void setCoutAcquisition(double coutAcquisition) { this.coutAcquisition = coutAcquisition; }
public EtatMachine getEtat() { return etat; }
public void setEtat(EtatMachine etat) { this.etat = etat; }
@Override
public String toString() {
return nom + " [" + etat + "]";
}
}
