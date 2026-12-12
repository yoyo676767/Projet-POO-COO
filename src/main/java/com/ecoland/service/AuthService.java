package com.ecoland.service;
import com.ecoland.model.Utilisateur;
import java.util.List;
public class AuthService {
    private final DataStore store = DataStore.getInstance();
    public Utilisateur authentifier(String email, String motDePasse) {
        for (Utilisateur u : store.getUtilisateurs()) {
            if (u.seConnecter(email, motDePasse)) {
                store.setUtilisateurConnecte(u);
                return u;
            }
        }
        return null;
    }
    public void deconnecter() {
        store.setUtilisateurConnecte(null);
    }
    public Utilisateur getUtilisateurConnecte() {
        return store.getUtilisateurConnecte();
    }
    public List<Utilisateur> listerUtilisateurs() {
        return store.getUtilisateurs();
    }
    public void ajouterUtilisateur(Utilisateur u) {
        store.getUtilisateurs().add(u);
    }
    public void supprimerUtilisateur(Utilisateur u) {
        store.getUtilisateurs().remove(u);
    }
}
