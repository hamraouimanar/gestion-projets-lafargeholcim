package com.example.gestionusine.repository;

import com.example.gestionusine.entity.ChefProjet;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ChefProjetRepository extends JpaRepository<ChefProjet, Long> {
}