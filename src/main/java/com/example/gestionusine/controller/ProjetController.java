package com.example.gestionusine.controller;

import com.example.gestionusine.blockchain.BlockchainService;
import com.example.gestionusine.entity.Projet;
import com.example.gestionusine.entity.ChefProjet;
import com.example.gestionusine.service.ChefProjetService;
import com.example.gestionusine.entity.Tache;
import com.example.gestionusine.service.ProjetService;
import com.example.gestionusine.service.TacheService;
import com.example.gestionusine.service.TechnicienService;
import com.example.gestionusine.service.ResourceService;
import com.example.gestionusine.service.SoustraitanceService;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import java.time.LocalDate;
import java.util.List;

@Controller
@RequestMapping("/projets")
public class ProjetController {

    private final ProjetService projetService;
    private final TechnicienService technicienService;
    private final ResourceService resourceService;
    private final TacheService tacheService;
    private final SoustraitanceService soustraitanceService;
    private final ChefProjetService chefProjetService;
    private final BlockchainService blockchainService;

    public ProjetController(
        ProjetService projetService,
        TechnicienService technicienService,
        ResourceService resourceService,
        TacheService tacheService,
        SoustraitanceService soustraitanceService,
        ChefProjetService chefProjetService,
        BlockchainService blockchainService) {
        this.projetService = projetService;
        this.technicienService = technicienService;
        this.resourceService = resourceService;
        this.tacheService = tacheService;
        this.soustraitanceService = soustraitanceService;
        this.chefProjetService = chefProjetService;
        this.blockchainService = blockchainService;
    }

    @GetMapping
    public String liste(Model model, Authentication auth) {
        String role = auth.getAuthorities().iterator().next().getAuthority();
        if (role.equals("ROLE_TECHNICIEN")) return "redirect:/mes-projets";
        model.addAttribute("projets", projetService.findAll());
        return "projets/list";
    }

    @GetMapping("/new")
    public String nouveau(Model model) {
        model.addAttribute("projet", new Projet());
        model.addAttribute("techniciens", technicienService.findAll());
        model.addAttribute("resources", resourceService.getAllResources());
        model.addAttribute("soustraitances", soustraitanceService.findAll());
        model.addAttribute("chefs", chefProjetService.findAll());
        return "projets/form";
    }

    @PostMapping("/save")
    public String sauvegarder(
        @ModelAttribute Projet projet,
        @RequestParam(required = false) List<Long> technicienIds,
        @RequestParam(required = false) List<Long> resourceIds,
        @RequestParam(required = false) List<Long> soustraitanceIds,
        @RequestParam(required = false) Long chefProjetId,
        HttpServletRequest request) {

        if (chefProjetId != null) {
            ChefProjet chef = chefProjetService.findById(chefProjetId);
            projet.setChefProjet(chef);
        } else {
            projet.setChefProjet(null);
        }

        if (projet.getTaches() != null) {
            projet.getTaches().forEach(t -> t.setProjet(projet));
        }

        Projet saved = projetService.save(projet);

        if (technicienIds != null && !technicienIds.isEmpty())
            projetService.affecterTechniciens(saved.getId(), technicienIds);

        if (resourceIds != null && !resourceIds.isEmpty())
            projetService.affecterResources(saved.getId(), resourceIds);

        if (soustraitanceIds != null && !soustraitanceIds.isEmpty())
            projetService.affecterSoustraitances(saved.getId(), soustraitanceIds);

        Projet projetComplet = projetService.findById(saved.getId());
        blockchainService.addProjetBlock(projetComplet);

        // Tâches
        int i = 0;
        while (request.getParameter("taches[" + i + "].titre") != null) {

            String titre = request.getParameter("taches[" + i + "].titre");

            if (titre != null && !titre.isEmpty()) {
                Tache tache = new Tache();
                tache.setTitre(titre);
                tache.setDescription(request.getParameter("taches[" + i + "].description"));

                String dateDebut = request.getParameter("taches[" + i + "].dateDebut");
                String dateFin = request.getParameter("taches[" + i + "].dateFin");

                if (dateDebut != null && !dateDebut.isEmpty())
                    tache.setDateDebut(LocalDate.parse(dateDebut));

                if (dateFin != null && !dateFin.isEmpty())
                    tache.setDateFin(LocalDate.parse(dateFin));

                tache.setPriorite(
                    request.getParameter("taches[" + i + "].priorite") != null
                        ? request.getParameter("taches[" + i + "].priorite")
                        : "MOYENNE"
                );

                tache.setProjet(saved);
                tache.setStatut("A_FAIRE");

                String techId = request.getParameter("taches[" + i + "].technicienId");
                if (techId != null && !techId.isEmpty()) {
                    technicienService.findById(Long.parseLong(techId))
                        .ifPresent(tache::setTechnicien);
                }

                tacheService.save(tache);
            }

            i++;
        }

        return "redirect:/projets";
    }

    @GetMapping("/edit/{id}")
    public String modifier(@PathVariable Long id, Model model) {
        model.addAttribute("projet", projetService.findById(id));
        model.addAttribute("techniciens", technicienService.findAll());
        model.addAttribute("resources", resourceService.getAllResources());
        model.addAttribute("soustraitances", soustraitanceService.findAll());
        model.addAttribute("chefs", chefProjetService.findAll());
        return "projets/form";
    }

    @GetMapping("/delete/{id}")
    public String supprimer(@PathVariable Long id) {
        projetService.delete(id);
        return "redirect:/projets";
    }

    @GetMapping("/details/{id}")
    public String details(@PathVariable Long id, Model model) {
        model.addAttribute("projet", projetService.findById(id));
        return "projets/details";
    }
}