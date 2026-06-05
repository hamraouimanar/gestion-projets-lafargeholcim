package com.example.gestionusine.repository;

import com.example.gestionusine.entity.Tache;
import com.example.gestionusine.entity.Projet;
import com.example.gestionusine.entity.Technicien;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface TacheRepository extends JpaRepository<Tache, Long> {
    List<Tache> findByActifTrue();
    List<Tache> findByProjetAndActifTrue(Projet projet);
    List<Tache> findByTechnicienAndActifTrue(Technicien technicien);
}