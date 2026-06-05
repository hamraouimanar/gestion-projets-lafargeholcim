package com.example.gestionusine.service;

import com.example.gestionusine.entity.Technicien;
import com.example.gestionusine.repository.TechnicienRepository;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@Service
public class TechnicienService {

    private final TechnicienRepository technicienRepository;

    public TechnicienService(TechnicienRepository technicienRepository) {
        this.technicienRepository = technicienRepository;
    }

    public List<Technicien> findAll() {
        return technicienRepository.findAll();
    }

    public Optional<Technicien> findById(Long id) {
        return technicienRepository.findById(id);
    }

    public Technicien save(Technicien technicien) {
        return technicienRepository.save(technicien);
    }

    public void delete(Long id) {
        technicienRepository.deleteById(id);
    }
}