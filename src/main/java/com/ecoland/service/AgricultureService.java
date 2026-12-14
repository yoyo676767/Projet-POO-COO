
package com.ecoland.service;

import com.ecoland.model.Agriculteur;
import com.ecoland.model.RecolteLivraison;
import com.ecoland.model.interfaces.Payable;
import java.time.LocalDate;
import java.util.List;
import java.util.stream.Collectors;

public class AgricultureService {

    private final DataStore store = DataStore.getInstance();

    public List<Agriculteur> listerAgriculteurs() {
        return store.getAgriculteurs();
    }

    public List<Agriculteur> rechercherAgriculteurs(String motCle) {
        if (motCle == null || motCle.trim().isEmpty()) {
            return listerAgriculteurs();
        }

        String q = motCle.toLowerCase().trim();

        return store.getAgriculteurs().stream()
                .filter(a -> a.getNom().toLowerCase().contains(q)
                        || a.getOrigine().toLowerCase().contains(q)
                        || a.getTelephone().contains(q))
                .collect(Collectors.toList());
    }

    public void ajouterAgriculteur(String nom, String genre, String email, String adresse,
                                   String tel, String origine) {
        int nextId = store.getAgriculteurs().stream()
                .mapToInt(Agriculteur::getId)
                .max()
                .orElse(10) + 1;

        store.getAgriculteurs().add(
                new Agriculteur(nextId, nom, genre, email, "1234", adresse, tel, origine)
        );
    }

    public void modifierAgriculteur(Agriculteur ag, String nom, String adresse, String tel,
                                    String origine) {
        ag.setNom(nom);
        ag.setAdresse(adresse);
        ag.setTelephone(tel);
        ag.setOrigine(origine);
    }

    public void supprimerAgriculteur(Agriculteur ag) {
        store.getAgriculteurs().remove(ag);
    }

    public RecolteLivraison enregistrerRecolteLivraison(
            Agriculteur ag,
            LocalDate date,
            String parcelle,
            double qteRecoltee,
            double qteLivree,
            double qteAcceptee,
            double prixKg,
            double paiementImmediat) {

        if (qteAcceptee > qteLivree) {
            throw new IllegalArgumentException(
                    "La quantité acceptée ne peut pas dépasser la quantité livrée."
            );
        }

        if (qteLivree > qteRecoltee) {
            throw new IllegalArgumentException(
                    "La quantité livrée ne peut pas dépasser la quantité récoltée."
            );
        }

        if (paiementImmediat < 0) {
            throw new IllegalArgumentException(
                    "Le paiement immédiat ne peut pas être négatif."
            );
        }

        int nextId = store.getRecoltes().stream()
                .mapToInt(RecolteLivraison::getId)
                .max()
                .orElse(0) + 1;

        RecolteLivraison recolte = new RecolteLivraison(
                nextId, ag, date, parcelle,
                qteRecoltee, qteLivree, qteAcceptee, prixKg
        );

        double valeur = recolte.calculerValeur();

        if (paiementImmediat > valeur) {
            throw new IllegalArgumentException(
                    "Le paiement immédiat ne peut pas dépasser la valeur de la livraison ("
                            + String.format("%.2f", valeur) + " DT)."
            );
        }

        store.getRecoltes().add(recolte);

        // Créance envers l'agriculteur et alimentation automatique du stock de matières premières
        ag.ajouterCreance(valeur);

        if (paiementImmediat > 0) {
            ag.enregistrerPaiement(paiementImmediat);
        }

        store.getStockFigues().approvisionner(qteAcceptee);

        return recolte;
    }

    public List<RecolteLivraison> listerRecoltes() {
        return store.getRecoltes();
    }

    public void payerAgriculteur(Agriculteur ag, double montant) {
        if (montant <= 0) {
            throw new IllegalArgumentException(
                    "Le montant du paiement doit être supérieur à 0."
            );
        }

        Payable payable = ag;

        if (montant > payable.getSoldeRestant()) {
            throw new IllegalArgumentException(
                    "Le montant dépasse le solde restant à payer ("
                            + String.format("%.2f", payable.getSoldeRestant()) + " DT)."
            );
        }

        payable.enregistrerPaiement(montant);
    }
}
