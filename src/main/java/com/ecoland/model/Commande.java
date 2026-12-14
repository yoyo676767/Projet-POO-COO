
package com.ecoland.model;

import com.ecoland.model.enums.StatutLivraison;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class Commande {

    private int idCommande;
    private String destinataire;
    private LocalDate dateCommande;
    private boolean estPayee;
    private StatutLivraison statutLivraison;
    private List<LigneCommande> lignes;

    public Commande(int idCommande, String destinataire, LocalDate dateCommande, boolean estPayee) {
        this.idCommande = idCommande;
        this.destinataire = destinataire;
        this.dateCommande = dateCommande;
        this.estPayee = estPayee;
        this.statutLivraison = StatutLivraison.EN_ATTENTE;
        this.lignes = new ArrayList<>();
    }

    public void ajouterLigne(LigneCommande ligne) {
        this.lignes.add(ligne);
    }

    public double calculerTotal() {
        return lignes.stream()
                .mapToDouble(LigneCommande::calculerSousTotal)
                .sum();
    }

    public int getQuantiteTotale() {
        return lignes.stream()
                .mapToInt(LigneCommande::getQuantite)
                .sum();
    }

    public String getResumeArticles() {
        StringBuilder sb = new StringBuilder();

        for (int i = 0; i < lignes.size(); i++) {
            sb.append(lignes.get(i).getProduit().getNom())
                    .append("\nx")
                    .append(lignes.get(i).getQuantite());

            if (i < lignes.size() - 1) {
                sb.append(", ");
            }
        }

        return sb.toString();
    }

    public int getIdCommande() {
        return idCommande;
    }

    public String getDestinataire() {
        return destinataire;
    }

    public LocalDate getDateCommande() {
        return dateCommande;
    }

    public boolean isEstPayee() {
        return estPayee;
    }

    public void setEstPayee(boolean estPayee) {
        this.estPayee = estPayee;
    }

    public StatutLivraison getStatutLivraison() {
        return statutLivraison;
    }

    public void setStatutLivraison(StatutLivraison statutLivraison) {
        this.statutLivraison = statutLivraison;
    }

    public List<LigneCommande> getLignes() {
        return lignes;
    }
}
