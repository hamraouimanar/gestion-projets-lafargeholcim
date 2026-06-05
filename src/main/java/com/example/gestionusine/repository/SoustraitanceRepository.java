package com.example.gestionusine.repository;

import com.example.gestionusine.entity.Soustraitance;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface SoustraitanceRepository 
    extends JpaRepository<Soustraitance, Long> {
}