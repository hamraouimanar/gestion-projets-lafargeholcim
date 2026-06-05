package com.example.gestionusine.controller;

import com.example.gestionusine.repository.*;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class DashboardController {

    private final ProjetRepository projetRepository;
    private final TechnicienRepository technicienRepository;
    private final ResourceRepository resourceRepository;
    private final SoustraitanceRepository soustraitanceRepository;
    private final UtilisateurRepository utilisateurRepository;

    public DashboardController(
        ProjetRepository projetRepository,
        TechnicienRepository technicienRepository,
        ResourceRepository resourceRepository,
        SoustraitanceRepository soustraitanceRepository,
        UtilisateurRepository utilisateurRepository) {
        this.projetRepository = projetRepository;
        this.technicienRepository = technicienRepository;
        this.resourceRepository = resourceRepository;
        this.soustraitanceRepository = soustraitanceRepository;
        this.utilisateurRepository = utilisateurRepository;
    }

    @GetMapping("/dashboard")
    public String dashboard(Model model) {
        model.addAttribute("totalProjets", projetRepository.count());
        model.addAttribute("totalTechniciens", technicienRepository.count());
        model.addAttribute("totalResources", resourceRepository.count());
        model.addAttribute("totalSoustraitances", soustraitanceRepository.count());
        model.addAttribute("totalUtilisateurs", utilisateurRepository.count());
        return "dashboard";
    }

    @GetMapping("/")
    public String home() {
        return "redirect:/dashboard";
    }
}