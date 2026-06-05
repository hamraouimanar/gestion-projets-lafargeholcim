package com.example.gestionusine.controller;

import com.example.gestionusine.entity.ChefProjet;
import com.example.gestionusine.entity.Projet;
import com.example.gestionusine.entity.Technicien;
import com.example.gestionusine.entity.Utilisateur;
import com.example.gestionusine.repository.UtilisateurRepository;
import com.example.gestionusine.service.ChefProjetService;
import com.example.gestionusine.service.ProjetService;
import com.example.gestionusine.service.TacheService;

import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;

@Controller
public class MesProjetController {

    private final ProjetService projetService;
    private final TacheService tacheService;
    private final UtilisateurRepository utilisateurRepository;
    private final ChefProjetService chefProjetService;

    public MesProjetController(
            ProjetService projetService,
            TacheService tacheService,
            UtilisateurRepository utilisateurRepository,
            ChefProjetService chefProjetService) {

        this.projetService = projetService;
        this.tacheService = tacheService;
        this.utilisateurRepository = utilisateurRepository;
        this.chefProjetService = chefProjetService;
    }

    // ================= TECHNICIEN =================

    @GetMapping("/mes-projets")
    public String mesProjets(Model model, Authentication auth) {

        String username = auth.getName();
        Utilisateur utilisateur = utilisateurRepository.findByUsername(username);

        List<Projet> mesProjets = new ArrayList<>();
        List<com.example.gestionusine.entity.Tache> mesTaches = new ArrayList<>();

        if (utilisateur != null && utilisateur.getTechnicien() != null) {

            Technicien technicien = utilisateur.getTechnicien();

            mesProjets = projetService.findByTechnicien(technicien);
            mesTaches = tacheService.findByTechnicien(technicien);
        }

        model.addAttribute("projets", mesProjets);
        model.addAttribute("mesTaches", mesTaches);
        model.addAttribute("username", username);
        model.addAttribute("utilisateur", utilisateur);

        return "mes-projets";
    }

    // ================= CHEF DE PROJET =================

    @GetMapping("/mes-projets-chef")
    public String mesProjetsChef(Model model, Authentication auth) {

        String username = auth.getName();
        Utilisateur utilisateur = utilisateurRepository.findByUsername(username);

        List<Projet> mesProjets = new ArrayList<>();

        if (utilisateur != null) {

            // Cherche le profil ChefProjet lié à cet utilisateur
            List<ChefProjet> tousChefs = chefProjetService.findAll();

            ChefProjet monProfil = tousChefs.stream()
                    .filter(c -> {
                        String nomComplet =
                                (c.getNom() + " " + c.getPrenom()).toLowerCase();

                        String nomUtil =
                                (utilisateur.getNom() + " "
                                        + utilisateur.getPrenom()).toLowerCase();

                        return nomComplet.equals(nomUtil);
                    })
                    .findFirst()
                    .orElse(null);

            if (monProfil != null) {

                // Récupère les projets du chef
                mesProjets = projetService.findAll().stream()
                        .filter(p -> p.getChefProjet() != null
                                && p.getChefProjet().getId()
                                .equals(monProfil.getId()))
                        .collect(Collectors.toList());
            }
        }

        // ===== Statistiques tâches =====

        int totalTaches = mesProjets.stream()
                .mapToInt(p ->
                        p.getTaches() != null
                                ? p.getTaches().size()
                                : 0)
                .sum();

        long tachesEnCours = mesProjets.stream()
                .flatMap(p ->
                        p.getTaches() != null
                                ? p.getTaches().stream()
                                : Stream.empty())
                .filter(t -> "EN_COURS".equals(t.getStatut()))
                .count();

        long tachesTerminees = mesProjets.stream()
                .flatMap(p ->
                        p.getTaches() != null
                                ? p.getTaches().stream()
                                : Stream.empty())
                .filter(t -> "TERMINE".equals(t.getStatut()))
                .count();

        // ===== Statistiques projets =====

        long projetsEnCours = mesProjets.stream()
                .filter(p -> "EN_COURS".equals(p.getStatut()))
                .count();

        long projetsTermines = mesProjets.stream()
                .filter(p -> "TERMINE".equals(p.getStatut()))
                .count();

        // ===== Envoi vers la vue =====

        model.addAttribute("projets", mesProjets);
        model.addAttribute("username", username);
        model.addAttribute("utilisateur", utilisateur);

        model.addAttribute("totalTaches", totalTaches);
        model.addAttribute("tachesEnCours", tachesEnCours);
        model.addAttribute("tachesTerminees", tachesTerminees);

        model.addAttribute("projetsEnCours", projetsEnCours);
        model.addAttribute("projetsTermines", projetsTermines);

        return "mes-projets-chef";
    }
}