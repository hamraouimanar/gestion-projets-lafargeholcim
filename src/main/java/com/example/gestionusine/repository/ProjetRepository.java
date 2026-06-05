package com.example.gestionusine.repository;

import com.example.gestionusine.entity.ChefProjet;
import com.example.gestionusine.entity.Projet;
import com.example.gestionusine.entity.Resource;
import com.example.gestionusine.entity.Technicien;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface ProjetRepository 
    extends JpaRepository<Projet, Long> {
    List<Projet> findByTechniciensContaining(Technicien technicien);
    List<Projet> findByResourcesContaining(Resource resource);
    List<Projet> findByChefProjet(ChefProjet chefProjet);

    }