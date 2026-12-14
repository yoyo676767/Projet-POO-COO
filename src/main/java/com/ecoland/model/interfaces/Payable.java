package com.ecoland.model.interfaces;
public interface Payable {
double calculerMontantDu();
void enregistrerPaiement(double montant);
double getSoldeRestant();
}
