package com.example.gestionusine.repository;

import com.example.gestionusine.entity.ChefProjet;
import com.example.gestionusine.entity.Technicien;
import com.example.gestionusine.entity.Utilisateur;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface UtilisateurRepository extends JpaRepository<Utilisateur, Long> {
    Utilisateur findByUsername(String username);
    Utilisateur findByTechnicien(Technicien technicien);
    Utilisateur findByChefProjet(ChefProjet chefProjet);

}