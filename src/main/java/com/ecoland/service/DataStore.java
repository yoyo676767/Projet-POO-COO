package com.ecoland.service;
import com.ecoland.model.*;
import com.ecoland.model.enums.*;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
public class DataStore {
private static DataStore instance;
private final List<Utilisateur> utilisateurs = new ArrayList<>();
private final List<Agriculteur> agriculteurs = new ArrayList<>();
private final List<RecolteLivraison> recoltes = new ArrayList<>();
private final StockMatierePremiere stockFigues = new StockMatierePremiere("Figues de Barbarie (Kesra/Fdhoul)", 1200.0);
private final List<Machine> machines = new ArrayList<>();
private final List<ChargeUsine> charges = new ArrayList<>();
private final List<Ouvriere> ouvrieres = new ArrayList<>();
private final List<LotProduction> lotsProduction = new ArrayList<>();
private final List<DechetProduction> dechets = new ArrayList<>();
private final List<AmenagementRoute> routes = new ArrayList<>();
private final List<CategorieProduit> categories = new ArrayList<>();
private final List<ProduitFini> produits = new ArrayList<>();
private final List<PointDeVente> pointsDeVente = new ArrayList<>();
private final List<Commande> commandes = new ArrayList<>();
private final List<Livraison> livraisons = new ArrayList<>();
private Utilisateur utilisateurConnecte;
private DataStore() {
        initialiserDonneesDemonstration();
    }
public static DataStore getInstance() {
if (instance == null) {
            instance = new DataStore();
        }
return instance;
    }
private void initialiserDonneesDemonstration() {
// 1. Utilisateurs (3 niveaux d'héritage)
        utilisateurs.add(new Administrateur(1, "Youssef Sinaoui", "Homme", "admin@ecoland.tn", "admin123", 
"ADM-01", LocalDate.of(2024, 9, 1), 3));
        utilisateurs.add(new ResponsableModule(2, "Rayen Guerchi", "Homme", "agri@ecoland.tn", "agri123", 
"RSP-02", LocalDate.of(2024, 9, 5), RoleUtilisateur.RESP_AGRICOLE));
        utilisateurs.add(new ResponsableModule(3, "Youssef Koumi", "Homme", "indus@ecoland.tn", "indus123", 
"RSP-03", LocalDate.of(2024, 9, 5), RoleUtilisateur.RESP_PRODUCTION));
        utilisateurs.add(new ResponsableModule(4, "Mohamed Achraf Ben Saad", "Homme", "rh@ecoland.tn", 
"rh123", "RSP-04", LocalDate.of(2024, 9, 5), RoleUtilisateur.RESP_RH));
        utilisateurs.add(new ResponsableModule(5, "Skander Hachicha", "Homme", "env@ecoland.tn", "env123", 
"RSP-05", LocalDate.of(2024, 9, 5), RoleUtilisateur.RESP_ENVIRONNEMENT));
        utilisateurs.add(new ResponsableModule(6, "Koussay Sbai", "Homme", "comm@ecoland.tn", "comm123", 
"RSP-06", LocalDate.of(2024, 9, 5), RoleUtilisateur.RESP_COMMERCIAL));
// 2. Agriculteurs partenaires (Kesra & Fdhoul)
        Agriculteur ag1 = new Agriculteur(11, "Salah Ben Ammar", "Homme", "salah.benammar@ecoland.tn", 
"1234", "Douar Ouled Ammar, Kesra", "98123456", "Kesra");
        Agriculteur ag2 = new Agriculteur(12, "Fatma Gharbi", "Femme", "fatma.gharbi@ecoland.tn", "1234", 
"Village Fdhoul, Siliana", "97234567", "Fdhoul");
        Agriculteur ag3 = new Agriculteur(13, "Mohsen Jelassi", "Homme", "mohsen.jelassi@ecoland.tn", 
"1234", "Route de Kesra, Siliana", "55345678", "Kesra");
        Agriculteur ag4 = new Agriculteur(14, "Hajer Ben Salem", "Femme", "hajer.bensalem@ecoland.tn", 
"1234", "Douar Fdhoul Nord, Siliana", "99456789", "Fdhoul");
        agriculteurs.add(ag1);
        agriculteurs.add(ag2);
        agriculteurs.add(ag3);
        agriculteurs.add(ag4);
// 3. Récoltes & livraisons (créance + paiement partiel enregistrés)
        ajouterRecolteDemonstration(ag1, LocalDate.of(2024, 10, 5), "Parcelle A1", 520.0, 500.0, 480.0, 
0.80, 200.0);
        ajouterRecolteDemonstration(ag2, LocalDate.of(2024, 10, 8), "Parcelle B2", 410.0, 400.0, 380.0, 
0.80, 304.0);
        ajouterRecolteDemonstration(ag3, LocalDate.of(2024, 10, 12), "Parcelle C1", 300.0, 290.0, 270.0, 
0.85, 100.0);
  // 4. Parc machines
        machines.add(new Machine(1, "Presse à froid PF-200", "Extraction huile de pépins", LocalDate.of(
2024, 3, 15), 18500.0, EtatMachine.OPERATIONNELLE));
        machines.add(new Machine(2, "Éplucheuse industrielle EP-50", "Épluchage et tri", LocalDate.of(2024, 
3, 20), 9200.0, EtatMachine.OPERATIONNELLE));
        machines.add(new Machine(3, "Séchoir solaire SS-10", "Séchage", LocalDate.of(2024, 5, 10), 6800.0, 
EtatMachine.EN_MAINTENANCE));
        machines.add(new Machine(4, "Broyeur de résidus BR-30", "Broyage de déchets", LocalDate.of(2024, 6, 
2), 7400.0, EtatMachine.OPERATIONNELLE));
// 5. Charges d'usine
        charges.add(new ChargeUsine(1, "Électricité", "Facture STEG - octobre 2024", 1250.0, LocalDate.of(
2024, 10, 31)));
        charges.add(new ChargeUsine(2, "Eau", "Facture SONEDE - octobre 2024", 380.0, LocalDate.of(2024, 10,
31)));
        charges.add(new ChargeUsine(3, "Maintenance", "Révision du séchoir solaire", 450.0, LocalDate.of(
2024, 11, 3)));
// 6. Ouvrières (impact social : emploi féminin)
        Ouvriere ouv1 = new Ouvriere(101, "Amel Trabelsi", "Femme", "amel.trabelsi@ecoland.tn", "1234", 
"OUV-01", LocalDate.of(2024, 9, 10), "Tri et conditionnement", 6.5);
        ouv1.ajouterHeures(120.0);
        ouv1.enregistrerPaiement(500.0);
        Ouvriere ouv2 = new Ouvriere(102, "Samia Dridi", "Femme", "samia.dridi@ecoland.tn", "1234", 
"OUV-02", LocalDate.of(2024, 9, 12), "Opératrice presse", 7.0);
        ouv2.ajouterHeures(110.0);
        ouv2.enregistrerPaiement(400.0);
        ouvrieres.add(ouv1);
        ouvrieres.add(ouv2);
// 7. Catalogue produits finis
        CategorieProduit catHuiles = new CategorieProduit(1, "Huiles");
        CategorieProduit catConfitures = new CategorieProduit(2, "Confitures & Sirops");
        CategorieProduit catCosmetiques = new CategorieProduit(3, "Cosmétiques");
        categories.add(catHuiles);
        categories.add(catConfitures);
        categories.add(catCosmetiques);
        ProduitFini pHuile = new ProduitFini(1, "Huile de pépins de figue de Barbarie 50ml", catHuiles, 
90.0, "Huile végétale pressée à froid", 40);
        ProduitFini pConfiture = new ProduitFini(2, "Confiture de figue de Barbarie 250g", catConfitures, 
9.5, "Confiture artisanale Kesra", 120);
        ProduitFini pSirop = new ProduitFini(3, "Sirop de figue de Barbarie 500ml", catConfitures, 12.0, 
"Sirop naturel sans conservateur", 80);
        ProduitFini pCreme = new ProduitFini(4, "Crème hydratante au figuier de Barbarie", catCosmetiques, 
25.0, "Soin visage à base d'huile de pépins", 60);
        produits.add(pHuile);
        produits.add(pConfiture);
        produits.add(pSirop);
        produits.add(pCreme);
// 8. Lots de production et déchets générés
        lotsProduction.add(new LotProduction(1, pConfiture, machines.get(1), 200.0, 300, 60.0, 1450.0, 
LocalDate.of(2024, 10, 10), LocalDate.of(2024, 10, 12)));
        lotsProduction.add(new LotProduction(2, pHuile, machines.get(0), 120.0, 80, 35.0, 2100.0, 
LocalDate.of(2024, 10, 20), LocalDate.of(2024, 10, 23)));
        dechets.add(new DechetProduction(1, "Résidus Lot #1 (" + pConfiture.getNom() + ")", 60.0, 60.0, 
40.0, LocalDate.of(2024, 10, 12)));
        dechets.add(new DechetProduction(2, "Résidus Lot #2 (" + pHuile.getNom() + ")", 35.0, 35.0, 20.0, 
LocalDate.of(2024, 10, 23)));
// 9. Aménagements de routes rurales
        routes.add(new AmenagementRoute(1, "Piste Kesra Nord", 2.5, 800.0, LocalDate.of(2024, 11, 5)));
        routes.add(new AmenagementRoute(2, "Chemin communal Fdhoul", 1.2, 450.0, LocalDate.of(2024, 11, 
18)));
// 10. Points de vente
        PointDeVente pdv1 = new PointDeVente(201, "Imed Chaabane", "Homme", "imed.chaabane@soukvert.tn", 
"1234", "Rue de la République, Siliana", "71234567", "Souk Vert Siliana");
        PointDeVente pdv2 = new PointDeVente(202, "Leila Ben Youssef", "Femme", 
"leila.benyoussef@terroir.tn", "1234", "Avenue Habib Bourguiba, Tunis", 
"71987654", "Boutique Terroir Tunis");
        pdv1.approvisionner(20, 20 * pConfiture.getPrixUnitaire());
        pointsDeVente.add(pdv1);
        pointsDeVente.add(pdv2);
// 11. Commandes et livraisons
         Commande cmd1 = new Commande(101, pdv1.getNomBoutique(), LocalDate.of(2024, 11, 10), true);
        cmd1.ajouterLigne(new LigneCommande(pConfiture, 20));
        commandes.add(cmd1);
        Livraison liv1 = new Livraison(501, cmd1, pdv1.getNomBoutique(), pdv1.getAdresse(), LocalDate.of(
              2024, 11, 13));
        liv1.setStatut(StatutLivraison.LIVREE);
        livraisons.add(liv1);
        Commande cmd2 = new Commande(102, pdv2.getNomBoutique(), LocalDate.of(2024, 11, 20), false);
        cmd2.ajouterLigne(new LigneCommande(pHuile, 10));
        commandes.add(cmd2);
        Livraison liv2 = new Livraison(502, cmd2, pdv2.getNomBoutique(), pdv2.getAdresse(), LocalDate.of(
              2024, 11, 24));
        liv2.setStatut(StatutLivraison.EN_COURS);
        livraisons.add(liv2);
    }
    private void ajouterRecolteDemonstration(Agriculteur ag, LocalDate date, String parcelle,
                                             double qteRecoltee, double qteLivree, double qteAcceptee,
                                             double prixKg, double paiement) {
        int nextId = recoltes.size() + 1;
        RecolteLivraison r = new RecolteLivraison(nextId, ag, date, parcelle, qteRecoltee, qteLivree, 
              qteAcceptee, prixKg);
        recoltes.add(r);
        ag.ajouterCreance(r.calculerValeur());
        if (paiement > 0) {
            ag.enregistrerPaiement(paiement);
        }
    }
    public List<Utilisateur> getUtilisateurs() { return utilisateurs; }
    public List<Agriculteur> getAgriculteurs() { return agriculteurs; }
    public List<RecolteLivraison> getRecoltes() { return recoltes; }
    public StockMatierePremiere getStockFigues() { return stockFigues; }
    public List<Machine> getMachines() { return machines; }
    public List<ChargeUsine> getCharges() { return charges; }
    public List<Ouvriere> getOuvrieres() { return ouvrieres; }
    public List<LotProduction> getLotsProduction() { return lotsProduction; }
    public List<DechetProduction> getDechets() { return dechets; }
    public List<AmenagementRoute> getRoutes() { return routes; }
    public List<CategorieProduit> getCategories() { return categories; }
    public List<ProduitFini> getProduits() { return produits; }
    public List<PointDeVente> getPointsDeVente() { return pointsDeVente; }
    public List<Commande> getCommandes() { return commandes; }
    public List<Livraison> getLivraisons() { return livraisons; }
    public Utilisateur getUtilisateurConnecte() { return utilisateurConnecte; }
    public void setUtilisateurConnecte(Utilisateur utilisateurConnecte) { this.utilisateurConnecte = 
          utilisateurConnecte; }
}
