package com.ecoland.service;
import com.ecoland.model.AmenagementRoute;
import com.ecoland.model.DechetProduction;
import java.time.LocalDate;
import java.util.List;
public class EnvironnementService {
private final DataStore store = DataStore.getInstance();
public List<DechetProduction> listerDechets() {
return store.getDechets();
}
public void enregistrerDechet(String type, double generee, double recuperee, double valorisee, LocalDate
date) {
if (valorisee > recuperee || recuperee > generee) {
throw new IllegalArgumentException("Cohérence requise : Valorisée <= Récupérée <= Générée.");
}
int nextId = store.getDechets().stream().mapToInt(DechetProduction::getId).max().orElse(0) + 1;
store.getDechets().add(new DechetProduction(nextId, type, generee, recuperee, valorisee, date));
}
public void valoriserDechet(DechetProduction d, double qteSupplementaire) {
if (d.getQteValoriseeKg() + qteSupplementaire > d.getQteRecupereeKg()) {
throw new IllegalArgumentException("Quantité récupérée insuffisante pour cette valorisation.");
}
d.setQteValoriseeKg(d.getQteValoriseeKg() + qteSupplementaire);
}
public List<AmenagementRoute> listerRoutes() {
return store.getRoutes();
}
public void enregistrerRoute(String zone, double km, double materiauKg, LocalDate date) {
int nextId = store.getRoutes().stream().mapToInt(AmenagementRoute::getId).max().orElse(0) + 1;
store.getRoutes().add(new AmenagementRoute(nextId, zone, km, materiauKg, date));
}
public void supprimerRoute(AmenagementRoute r) {
store.getRoutes().remove(r);
}
}
