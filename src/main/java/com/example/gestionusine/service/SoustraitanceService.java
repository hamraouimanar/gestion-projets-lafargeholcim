package com.example.gestionusine.service;

import com.example.gestionusine.entity.Soustraitance;
import com.example.gestionusine.entity.Projet;
import com.example.gestionusine.repository.SoustraitanceRepository;
import com.example.gestionusine.repository.ProjetRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class SoustraitanceService {

    private final SoustraitanceRepository soustraitanceRepository;
    private final ProjetRepository projetRepository; // ✅ AJOUT

    // ✅ constructeur corrigé
    public SoustraitanceService(SoustraitanceRepository soustraitanceRepository,
                               ProjetRepository projetRepository) {
        this.soustraitanceRepository = soustraitanceRepository;
        this.projetRepository = projetRepository;
    }

    public List<Soustraitance> findAll() {
        return soustraitanceRepository.findAll();
    }

    public Soustraitance findById(Long id) {
        return soustraitanceRepository.findById(id).orElse(null);
    }

    public Soustraitance save(Soustraitance soustraitance) {
        return soustraitanceRepository.save(soustraitance);
    }

    public void delete(Long id) {

        Soustraitance s = soustraitanceRepository.findById(id).orElse(null);

        if (s != null) {

            List<Projet> projets = projetRepository.findAll();

            for (Projet p : projets) {
                if (p.getSoustraitances().contains(s)) {
                    p.getSoustraitances().remove(s);
                    projetRepository.save(p);
                }
            }

            soustraitanceRepository.deleteById(id);
        }
    }
}