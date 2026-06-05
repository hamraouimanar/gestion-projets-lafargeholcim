package com.example.gestionusine.controller;

import com.example.gestionusine.entity.ChefProjet;
import com.example.gestionusine.entity.Projet;
import com.example.gestionusine.entity.Role;
import com.example.gestionusine.entity.Utilisateur;
import com.example.gestionusine.repository.UtilisateurRepository;
import com.example.gestionusine.service.ChefProjetService;
import com.example.gestionusine.service.ProjetService;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequestMapping("/chefs")
public class ChefProjetController {

    private final ChefProjetService chefProjetService;
    private final ProjetService projetService;
    private final UtilisateurRepository utilisateurRepository;
    private final PasswordEncoder passwordEncoder;

    public ChefProjetController(
            ChefProjetService chefProjetService,
            ProjetService projetService,
            UtilisateurRepository utilisateurRepository,
            PasswordEncoder passwordEncoder) {

        this.chefProjetService = chefProjetService;
        this.projetService = projetService;
        this.utilisateurRepository = utilisateurRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @GetMapping
    public String liste(Model model) {
        model.addAttribute("chefs", chefProjetService.findAll());
        return "chefs/list";
    }

    @GetMapping("/new")
    public String nouveau(Model model) {
        model.addAttribute("chef", new ChefProjet());
        return "chefs/form";
    }

    @PostMapping("/save")
    public String sauvegarder(@ModelAttribute ChefProjet chef) {

        ChefProjet saved = chefProjetService.save(chef);

        // username : prenom.nom
        String username = saved.getPrenom().toLowerCase().trim()
                + "."
                + saved.getNom().toLowerCase().trim();

        username = username.replaceAll("[^a-z0-9.]", "");

        // mot de passe
        String password = saved.getPrenom().toLowerCase().trim() + "-chef123";

        // créer compte utilisateur si inexistant
        if (utilisateurRepository.findByUsername(username) == null) {

            Utilisateur utilisateur = new Utilisateur();

            utilisateur.setUsername(username);
            utilisateur.setPassword(passwordEncoder.encode(password));

            utilisateur.setNom(saved.getNom());
            utilisateur.setPrenom(saved.getPrenom());

            utilisateur.setEmail(
                    saved.getEmail() != null
                            ? saved.getEmail()
                            : username + "@lafargeholcim.ma"
            );

            utilisateur.setRole(Role.CHEF_PROJET);

            utilisateur.setChefProjet(saved);

            utilisateurRepository.save(utilisateur);

            System.out.println("✅ Compte chef créé : "
                    + username + " / " + password);
        }

        return "redirect:/chefs";
    }

    @GetMapping("/edit/{id}")
    public String modifier(@PathVariable Long id, Model model) {

        model.addAttribute("chef", chefProjetService.findById(id));

        return "chefs/form";
    }

    @GetMapping("/delete/{id}")
    public String supprimer(@PathVariable Long id) {

        ChefProjet chef = chefProjetService.findById(id);

        if (chef != null) {

            List<Projet> projets = projetService.findAll();

            for (Projet projet : projets) {

                if (projet.getChefProjet() != null
                        && projet.getChefProjet().getId().equals(id)) {

                    projet.setChefProjet(null);

                    projetService.save(projet);
                }
            }

            Utilisateur utilisateur =
                    utilisateurRepository.findByChefProjet(chef);

            if (utilisateur != null) {
                utilisateurRepository.delete(utilisateur);
            }

            chefProjetService.delete(id);
        }

        return "redirect:/chefs";
    }
}