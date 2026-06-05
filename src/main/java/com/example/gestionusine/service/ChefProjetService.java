package com.example.gestionusine.service;

import com.example.gestionusine.entity.ChefProjet;
import com.example.gestionusine.repository.ChefProjetRepository;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class ChefProjetService {

    private final ChefProjetRepository chefProjetRepository;

    public ChefProjetService(ChefProjetRepository chefProjetRepository) {
        this.chefProjetRepository = chefProjetRepository;
    }

    public List<ChefProjet> findAll() {
        return chefProjetRepository.findAll();
    }

    public ChefProjet findById(Long id) {
        return chefProjetRepository.findById(id).orElse(null);
    }

    public ChefProjet save(ChefProjet chefProjet) {
        return chefProjetRepository.save(chefProjet);
    }

    public void delete(Long id) {
        chefProjetRepository.deleteById(id);
    }
}