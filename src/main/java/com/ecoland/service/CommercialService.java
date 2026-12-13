package com.ecoland.service;
import com.ecoland.model.*;
import com.ecoland.model.enums.StatutLivraison;
import java.time.LocalDate;
import java.util.List;
import java.util.stream.Collectors;
public class CommercialService {
private final DataStore store = DataStore.getInstance();
public List<CategorieProduit> listerCategories() { return store.getCategories(); }
public List<ProduitFini> listerProduits() { return store.getProduits(); }
public List<ProduitFini> rechercherProduits(String motCle) {
if (motCle == null || motCle.trim().isEmpty()) {
return listerProduits();
}
String q = motCle.toLowerCase().trim();
return store.getProduits().stream()
.filter(p -> p.getNom().toLowerCase().contains(q) || p.getNomCategorie().toLowerCase(
).contains(q))
.collect(Collectors.toList());
}
public void ajouterProduit(String nom, CategorieProduit cat, double prix, String desc, int stock) {
int nextId = store.getProduits().stream().mapToInt(ProduitFini::getId).max().orElse(0) + 1;
store.getProduits().add(new ProduitFini(nextId, nom, cat, prix, desc, stock));
}
public void modifierProduit(ProduitFini p, String nom, CategorieProduit cat, double prix, String desc,
int stock) {
p.setNom(nom);
p.setCategorie(cat);
p.setPrixUnitaire(prix);
p.setDescription(desc);
p.setStockDisponible(stock);
}
public void supprimerProduit(ProduitFini p) {
store.getProduits().remove(p);
}
public Commande creerCommande(String destinataire, String adresseLivraison, ProduitFini produit, int
quantite, boolean payee) {
if (!produit.retirerStock(quantite)) {
throw new IllegalStateException("Stock insuffisant pour " + produit.getNom() + " (Disponible : "
+ produit.getStockDisponible() + ").");
}
int nextCmdId = store.getCommandes().stream().mapToInt(Commande::getIdCommande).max().orElse(100) +
1;
Commande cmd = new Commande(nextCmdId, destinataire, LocalDate.now(), payee);
cmd.ajouterLigne(new LigneCommande(produit, quantite));
store.getCommandes().add(cmd);
int nextLivId = store.getLivraisons().stream().mapToInt(Livraison::getIdLivraison).max().orElse(500)
+ 1;
store.getLivraisons().add(new Livraison(nextLivId, cmd, destinataire, adresseLivraison,
LocalDate.now().plusDays(3)));
return cmd;
}
public List<Commande> listerCommandes() {
return store.getCommandes();
}
public void marquerCommandePayee(Commande cmd) {
cmd.setEstPayee(true);
}
public List<Livraison> listerLivraisons() {
return store.getLivraisons();
}
public void mettreAJourStatutLivraison(Livraison liv, StatutLivraison nouveauStatut) {
liv.setStatut(nouveauStatut);
}
  public List<PointDeVente> listerPointsDeVente() {
return store.getPointsDeVente();
}
public void ajouterPointDeVente(String responsable, String genre, String email, String adresse,
String tel, String nomBoutique) {
int nextId = store.getPointsDeVente().stream().mapToInt(PointDeVente::getId).max().orElse(200) + 1;
store.getPointsDeVente().add(new PointDeVente(nextId, responsable, genre, email, "1234", adresse,
tel, nomBoutique));
}
public void approvisionnerPointDeVente(PointDeVente pdv, ProduitFini produit, int quantite) {
if (!produit.retirerStock(quantite)) {
throw new IllegalStateException("Stock insuffisant pour " + produit.getNom() + " (Disponible : "
+ produit.getStockDisponible() + ").");
}
pdv.approvisionner(quantite, quantite * produit.getPrixUnitaire());
}
}
