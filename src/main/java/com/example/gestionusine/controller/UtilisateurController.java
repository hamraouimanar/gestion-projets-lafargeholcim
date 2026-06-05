package com.example.gestionusine.controller;

import com.example.gestionusine.entity.Utilisateur;
import com.example.gestionusine.entity.Role;
import com.example.gestionusine.repository.UtilisateurRepository;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/utilisateurs")
public class UtilisateurController {

    private final UtilisateurRepository utilisateurRepository;
    private final PasswordEncoder passwordEncoder;

    public UtilisateurController(
        UtilisateurRepository utilisateurRepository,
        PasswordEncoder passwordEncoder) {
        this.utilisateurRepository = utilisateurRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @GetMapping
    public String liste(Model model) {
        model.addAttribute("utilisateurs", utilisateurRepository.findAll());
        return "utilisateurs/list";
    }

    @GetMapping("/new")
    public String nouveau(Model model) {
        model.addAttribute("utilisateur", new Utilisateur());
        model.addAttribute("roles", Role.values());
        return "utilisateurs/form";
    }

    @PostMapping("/save")
    public String sauvegarder(@ModelAttribute Utilisateur utilisateur) {
        if (utilisateur.getId() == null) {
            utilisateur.setPassword(passwordEncoder.encode(utilisateur.getPassword()));
        }
        utilisateurRepository.save(utilisateur);
        return "redirect:/utilisateurs";
    }

    @GetMapping("/delete/{id}")
    public String supprimer(@PathVariable Long id) {
        utilisateurRepository.deleteById(id);
        return "redirect:/utilisateurs";
    }
}