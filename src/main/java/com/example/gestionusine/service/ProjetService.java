package com.example.gestionusine.service;
import com.example.gestionusine.blockchain.BlockchainService;
import com.example.gestionusine.entity.ChefProjet;
import com.example.gestionusine.entity.Projet;
import com.example.gestionusine.entity.Resource;
import com.example.gestionusine.entity.Soustraitance;
import com.example.gestionusine.entity.Technicien;
import com.example.gestionusine.repository.ProjetRepository;
import com.example.gestionusine.repository.ResourceRepository;
import com.example.gestionusine.repository.SoustraitanceRepository;
import com.example.gestionusine.repository.TechnicienRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

@Service
public class ProjetService {
    private final ProjetRepository projetRepository;
    private final TechnicienRepository technicienRepository;
    private final ResourceRepository resourceRepository;
    private final SoustraitanceRepository soustraitanceRepository;

    @Autowired
    private BlockchainService blockchainService;

    public ProjetService(
        ProjetRepository projetRepository,
        TechnicienRepository technicienRepository,
        ResourceRepository resourceRepository,
        SoustraitanceRepository soustraitanceRepository) {
        this.projetRepository = projetRepository;
        this.technicienRepository = technicienRepository;
        this.resourceRepository = resourceRepository;
        this.soustraitanceRepository = soustraitanceRepository;
    }

    public List<Projet> findAll() {
        return projetRepository.findAll();
    }

    public Projet findById(Long id) {
        return projetRepository.findById(id).orElse(null);
    }

    public Projet save(Projet projet) {
        if (projet.getTaches() != null) {
            projet.getTaches().forEach(tache -> {
                tache.setProjet(projet);
            });
        }
        Projet saved = projetRepository.save(projet);

       

        return saved;
    }

    public void delete(Long id) {
        projetRepository.deleteById(id);
    }

    public List<Projet> findByTechnicien(Technicien technicien) {
        return projetRepository.findByTechniciensContaining(technicien);
    }

    public void affecterTechniciens(Long projetId, List<Long> technicienIds) {
        Projet projet = findById(projetId);
        Set<Technicien> techniciens = new HashSet<>(technicienRepository.findAllById(technicienIds));
        projet.setTechniciens(techniciens);
        projetRepository.save(projet);
    }

    public void affecterResources(Long projetId, List<Long> resourceIds) {
        Projet projet = findById(projetId);
        Set<Resource> resources = new HashSet<>(resourceRepository.findAllById(resourceIds));
        projet.setResources(resources);
        projetRepository.save(projet);
    }

    public void affecterSoustraitances(Long projetId, List<Long> soustraitanceIds) {
        Projet projet = findById(projetId);
        Set<Soustraitance> soustraitances = new HashSet<>(soustraitanceRepository.findAllById(soustraitanceIds));
        projet.setSoustraitances(soustraitances);
        projetRepository.save(projet);
    }

    public List<Projet> findByChefProjet(ChefProjet chefProjet) {
        return projetRepository.findByChefProjet(chefProjet);
    }
}