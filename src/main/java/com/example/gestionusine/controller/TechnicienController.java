package com.example.gestionusine.controller;

import com.example.gestionusine.entity.Role;
import com.example.gestionusine.entity.Technicien;
import com.example.gestionusine.entity.Utilisateur;
import com.example.gestionusine.repository.UtilisateurRepository;
import com.example.gestionusine.service.TechnicienService;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/techniciens")
public class TechnicienController {

    private final TechnicienService technicienService;
    private final UtilisateurRepository utilisateurRepository;
    private final PasswordEncoder passwordEncoder;

    public TechnicienController(
        TechnicienService technicienService,
        UtilisateurRepository utilisateurRepository,
        PasswordEncoder passwordEncoder) {
        this.technicienService = technicienService;
        this.utilisateurRepository = utilisateurRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @GetMapping
    public String list(Model model) {
        model.addAttribute("techniciens", technicienService.findAll());
        return "techniciens/list";
    }

    @GetMapping("/new")
    public String createForm(Model model) {
        model.addAttribute("technicien", new Technicien());
        return "techniciens/form";
    }

    @PostMapping("/save")
    public String save(@ModelAttribute Technicien technicien) {
        Technicien saved = technicienService.save(technicien);

        // Username = prenom.nom en minuscules (ex: ahmed.benali)
        String username = (saved.getPrenom().toLowerCase().trim()
                        + "."
                        + saved.getNom().toLowerCase().trim())
                        .replaceAll("[^a-z0-9.]", "");

        // Password = prenom-tech123 (ex: ahmed-tech123)
        String rawPassword = saved.getPrenom().toLowerCase().trim() + "-tech123";

        // Créer le compte seulement s'il n'existe pas déjà
        if (utilisateurRepository.findByUsername(username) == null) {
            Utilisateur utilisateur = new Utilisateur();
            utilisateur.setUsername(username);
            utilisateur.setPassword(passwordEncoder.encode(rawPassword));
            utilisateur.setNom(saved.getNom());
            utilisateur.setPrenom(saved.getPrenom());
            utilisateur.setEmail(username + "@lafargeholcim.ma");
            utilisateur.setRole(Role.TECHNICIEN);
            utilisateur.setTechnicien(saved);
            utilisateurRepository.save(utilisateur);

            System.out.println("✅ Compte créé — username: " + username + " / password: " + rawPassword);
        }

        return "redirect:/techniciens";
    }

    @GetMapping("/edit/{id}")
    public String editForm(@PathVariable Long id, Model model) {
        Model attribute = model.addAttribute("technicien", technicienService.findById(id)
            .orElseThrow(() -> new IllegalArgumentException("Introuvable: " + id)));
        return "techniciens/form";
    }

    @GetMapping("/delete/{id}")
    public String delete(@PathVariable Long id) {
        technicienService.findById(id).ifPresent(technicien -> {
            Utilisateur u = utilisateurRepository.findByTechnicien(technicien);
            if (u != null) utilisateurRepository.delete(u);
        });
        technicienService.delete(id);
        return "redirect:/techniciens";
    }
}