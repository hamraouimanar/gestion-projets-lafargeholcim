package com.example.gestionusine.service;

import com.example.gestionusine.entity.Projet;
import com.example.gestionusine.entity.Resource;
import com.example.gestionusine.repository.ProjetRepository;
import com.example.gestionusine.repository.ResourceRepository;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ResourceServiceImpl implements ResourceService {

    private final ResourceRepository resourceRepository;
    private final ProjetRepository projetRepository;

    public ResourceServiceImpl(ResourceRepository resourceRepository,
                               ProjetRepository projetRepository) {
        this.resourceRepository = resourceRepository;
        this.projetRepository = projetRepository;
    }

    @Override
    public List<Resource> getAllResources() {
        return resourceRepository.findAll();
    }

    @Override
    public Resource getResourceById(Long id) {
        return resourceRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Resource non trouvée : " + id));
    }

    @Override
    public Resource saveResource(Resource resource) {
        return resourceRepository.save(resource);
    }

    @Override
    @Transactional
    public void deleteResource(Long id) {

        Resource resource = resourceRepository.findById(id).orElse(null);

        if (resource != null) {

            List<Projet> projets = projetRepository.findByResourcesContaining(resource);

            for (Projet projet : projets) {
                projet.getResources().remove(resource);
                projetRepository.save(projet);
            }

            resourceRepository.deleteById(id);
        }
    }
}