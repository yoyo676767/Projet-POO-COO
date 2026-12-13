package com.ecoland.service;
import com.ecoland.model.*;
import com.ecoland.model.enums.StatutLivraison;
import com.ecoland.model.interfaces.Payable;
import com.ecoland.model.interfaces.Valorisable;
import java.util.ArrayList;
import java.util.List;
public class DashboardService {
private final DataStore store = DataStore.getInstance();
public double getTotalRecolteKg() {
return store.getRecoltes().stream().mapToDouble(RecolteLivraison::getQteRecoltee).sum();
}
public double getTotalLivreKg() {
return store.getRecoltes().stream().mapToDouble(RecolteLivraison::getQteLivree).sum();
}
public double getTotalAccepteKg() {
return store.getRecoltes().stream().mapToDouble(RecolteLivraison::getQteAcceptee).sum();
}
public double getTotalDuAgriculteurs() {
return store.getAgriculteurs().stream().mapToDouble(Agriculteur::calculerMontantDu).sum();
}
public double getTotalPayeAgriculteurs() {
return store.getAgriculteurs().stream().mapToDouble(Agriculteur::getTotalPaye).sum();
}
public double getResteAPayerAgriculteurs() {
return store.getAgriculteurs().stream().mapToDouble(Agriculteur::getSoldeRestant).sum();
}
public double getStockMatieresPremieresKg() {
return store.getStockFigues().getQuantiteDisponibleKg();
}
public int getTotalUnitesProduites() {
return store.getLotsProduction().stream().mapToInt(LotProduction::getQuantiteProduite).sum();
}
public double getCoutTotalProduction() {
return store.getLotsProduction().stream().mapToDouble(LotProduction::getCoutProduction).sum();
}
public long getNombreFemmesEmployes() {
return store.getOuvrieres().stream().filter(Utilisateur::isFemme).count();
}
public int getNombreOuvrieres() {
return store.getOuvrieres().size();
}
public double getTotalDechetsGeneresKg() {
return store.getDechets().stream().mapToDouble(DechetProduction::getQteGenereeKg).sum();
}
public double getTotalDechetsValorisesKg() {
return store.getDechets().stream().mapToDouble(DechetProduction::getQteValoriseeKg).sum();
}
public double getTauxValorisationGlobal() {
double generes = getTotalDechetsGeneresKg();
return generes <= 0 ? 0.0 : (getTotalDechetsValorisesKg() / generes) * 100.0;
}
public double getTotalKmRoutesAmenages() {
return store.getRoutes().stream().mapToDouble(AmenagementRoute::getKmAmenages).sum();
}
public double getTotalMateriauRoutierKg() {
return store.getRoutes().stream().mapToDouble(AmenagementRoute::getQteMateriauKg).sum();
}
public int getNombreCommandes() {
  return store.getCommandes().size();
}
public double getChiffreAffairesEncaisse() {
return store.getCommandes().stream()
.filter(Commande::isEstPayee)
.mapToDouble(Commande::calculerTotal)
.sum();
}
public long getNombreLivraisons(StatutLivraison statut) {
return store.getLivraisons().stream().filter(l -> l.getStatut() == statut).count();
}
public double getTotalChargesUsine() {
return store.getCharges().stream().mapToDouble(ChargeUsine::getMontant).sum();
}
public double getValeurTotaleValorisee() {
List<Valorisable> valorisables = new ArrayList<>();
valorisables.addAll(store.getRecoltes());
valorisables.addAll(store.getDechets());
return valorisables.stream().mapToDouble(Valorisable::calculerValeur).sum();
}
public double getTotalDettesEnCours() {
List<Payable> payables = new ArrayList<>();
payables.addAll(store.getAgriculteurs());
payables.addAll(store.getOuvrieres());
return payables.stream().mapToDouble(Payable::getSoldeRestant).sum();
}
}
