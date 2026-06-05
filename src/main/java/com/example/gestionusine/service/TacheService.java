package com.example.gestionusine.service;

import com.example.gestionusine.entity.Tache;
import com.example.gestionusine.entity.Projet;
import com.example.gestionusine.entity.Technicien;
import com.example.gestionusine.repository.TacheRepository;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class TacheService {

    private final TacheRepository tacheRepository;

    public TacheService(TacheRepository tacheRepository) {
        this.tacheRepository = tacheRepository;
    }

    public List<Tache> findAll() {
        return tacheRepository.findByActifTrue();
    }

    public List<Tache> findByProjet(Projet projet) {
        return tacheRepository.findByProjetAndActifTrue(projet);
    }

    public List<Tache> findByTechnicien(Technicien technicien) {
        return tacheRepository.findByTechnicienAndActifTrue(technicien);
    }

    public Tache findById(Long id) {
        return tacheRepository.findById(id).orElse(null);
    }

    public Tache save(Tache tache) {
        return tacheRepository.save(tache);
    }

    public void desactiver(Long id) {
        tacheRepository.findById(id).ifPresent(t -> {
            t.setActif(false);
            tacheRepository.save(t);
        });
    }
}