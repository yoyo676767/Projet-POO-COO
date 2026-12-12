package com.ecoland.model;
import com.ecoland.model.enums.RoleUtilisateur;
import java.time.LocalDate;
public class ResponsableModule extends ActeurInterne {
    private RoleUtilisateur roleAttribue;
    public ResponsableModule(int id, String nom, String genre, String email, String motDePasse,
                             String matricule, LocalDate dateRecrutement, RoleUtilisateur roleAttribue) {
        super(id, nom, genre, email, motDePasse, matricule, dateRecrutement);
        this.roleAttribue = roleAttribue;
    }
    @Override
    public RoleUtilisateur getRole() {
        return roleAttribue;
    }
    public void setRoleAttribue(RoleUtilisateur roleAttribue) {
        this.roleAttribue = roleAttribue;
    }
}
