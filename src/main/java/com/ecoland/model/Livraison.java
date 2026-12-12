package com.ecoland.model;
import com.ecoland.model.enums.StatutLivraison;
import java.time.LocalDate;
public class Livraison {
private int idLivraison;
private Commande commande;
private String destinataire;
private String adresse;
private LocalDate datePrevue;
private StatutLivraison statut;
public Livraison(int idLivraison, Commande commande, String destinataire, String adresse,
LocalDate datePrevue) {
this.idLivraison = idLivraison;
this.commande = commande;
this.destinataire = destinataire;
this.adresse = adresse;
this.datePrevue = datePrevue;
this.statut = StatutLivraison.EN_ATTENTE;
}
public int getIdLivraison() { return idLivraison; }
public Commande getCommande() { return commande; }
public int getIdCommandeRef() { return commande.getIdCommande(); }
public int getQuantiteTotale() { return commande.getQuantiteTotale(); }
public String getDestinataire() { return destinataire; }
public String getAdresse() { return adresse; }
public LocalDate getDatePrevue() { return datePrevue; }
public StatutLivraison getStatut() { return statut; }
public void setStatut(StatutLivraison statut) {
this.statut = statut;
if (this.commande != null) {
this.commande.setStatutLivraison(statut);
}
}
}
