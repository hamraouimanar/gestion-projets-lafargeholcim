package com.example.gestionusine.controller;

import com.example.gestionusine.entity.Tache;
import com.example.gestionusine.entity.Projet;
import com.example.gestionusine.service.TacheService;
import com.example.gestionusine.service.ProjetService;
import com.example.gestionusine.service.TechnicienService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/taches")
public class TacheController {

    private final TacheService tacheService;
    private final ProjetService projetService;
    private final TechnicienService technicienService;

    public TacheController(
        TacheService tacheService,
        ProjetService projetService,
        TechnicienService technicienService) {
        this.tacheService = tacheService;
        this.projetService = projetService;
        this.technicienService = technicienService;
    }

    @GetMapping("/projet/{projetId}")
    public String tachesParProjet(@PathVariable Long projetId, Model model) {
        Projet projet = projetService.findById(projetId);
        model.addAttribute("projet", projet);
        model.addAttribute("taches", tacheService.findByProjet(projet));
        model.addAttribute("techniciens", technicienService.findAll());
        return "taches/list";
    }

    @GetMapping("/new/{projetId}")
    public String nouveau(@PathVariable Long projetId, Model model) {
        Tache tache = new Tache();
        tache.setProjet(projetService.findById(projetId));
        model.addAttribute("tache", tache);
        model.addAttribute("projet", projetService.findById(projetId));
        model.addAttribute("techniciens", technicienService.findAll());
        return "taches/form";
    }

    @PostMapping("/save")
    public String sauvegarder(
        @ModelAttribute Tache tache,
        @RequestParam Long projetId,
        @RequestParam(required = false) Long technicienId) {
        tache.setProjet(projetService.findById(projetId));
        if (technicienId != null) {
            technicienService.findById(technicienId)
                .ifPresent(tache::setTechnicien);
        }
        tacheService.save(tache);
        return "redirect:/taches/projet/" + projetId;
    }

    @GetMapping("/edit/{id}")
    public String modifier(@PathVariable Long id, Model model) {
        Tache tache = tacheService.findById(id);
        model.addAttribute("tache", tache);
        model.addAttribute("projet", tache.getProjet());
        model.addAttribute("techniciens", technicienService.findAll());
        return "taches/form";
    }

    @GetMapping("/desactiver/{id}")
    public String desactiver(@PathVariable Long id) {
        Tache tache = tacheService.findById(id);
        Long projetId = tache.getProjet().getId();
        tacheService.desactiver(id);
        return "redirect:/taches/projet/" + projetId;
    }

    @GetMapping("/changer-statut/{id}/{statut}")
    public String changerStatut(@PathVariable Long id, @PathVariable String statut) {
        Tache tache = tacheService.findById(id);
        Long projetId = tache.getProjet().getId();
        tache.setStatut(statut);
        tacheService.save(tache);
        return "redirect:/taches/projet/" + projetId;
    }
}