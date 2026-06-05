package com.example.gestionusine.controller;

import com.example.gestionusine.entity.Tache;
import com.example.gestionusine.repository.TacheRepository;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import java.util.List;

@Controller
public class CalendrierController {

    private final TacheRepository tacheRepository;

    public CalendrierController(TacheRepository tacheRepository) {
        this.tacheRepository = tacheRepository;
    }

    @GetMapping("/calendrier")
    public String calendrier(Model model) {
        List <Tache> taches = tacheRepository.findByActifTrue(); 
        
        StringBuilder sb = new StringBuilder("[");
        boolean first = true;

        for (Tache tache : taches) {

            if (tache == null) continue;
           
            if (tache.getDateDebut() == null ||
                tache.getDateFin() == null)
                continue;
            

            if (tache.getTitre() == null ||
                tache.getTitre().trim().isEmpty())
                continue;

            String color;

            switch (tache.getStatut()) {

                case "TERMINE":
                    color = "#28a745";
                    break;

                case "EN_COURS":
                    color = "#4a9fd4";
                    break;

                default:
                    color = "#6c757d";
            }

            String projet = "";

            if (tache.getProjet() != null) {
                projet = escape(tache.getProjet().getNom());
            }

            String technicien = "Non assigné";

            if (tache.getTechnicien() != null) {
                technicien =
                        escape(tache.getTechnicien().getNom()
                                + " "
                                + tache.getTechnicien().getPrenom());
            }

            if (!first) {
                sb.append(",");
            }
            

            first = false ; 

            sb.append("{")
                    .append("\"id\":").append(tache.getId()).append(",")
                    .append("\"title\":\"")
                    .append(escape(tache.getTitre()))
                    .append(" - ")
                    .append(projet)
                    .append("\",")

                    .append("\"start\":\"")
                    .append(tache.getDateDebut())
                    .append("\",")

                    .append("\"end\":\"")
                    .append(tache.getDateFin().plusDays(1))
                    .append("\",")

                    .append("\"backgroundColor\":\"")
                    .append(color)
                    .append("\",")

                    .append("\"borderColor\":\"")
                    .append(color)
                    .append("\",")

                    .append("\"textColor\":\"#ffffff\",")

                    .append("\"extendedProps\":{")

                    .append("\"statut\":\"")
                    .append(tache.getStatut())
                    .append("\",")

                    .append("\"priorite\":\"")
                    .append(tache.getPriorite())
                    .append("\",")

                    .append("\"projet\":\"")
                    .append(projet)
                    .append("\",")

                    .append("\"technicien\":\"")
                    .append(technicien)
                    .append("\",")

                    .append("\"description\":\"")
                    .append(
                            tache.getDescription() != null
                                    ? escape(tache.getDescription())
                                    : ""
                    )
                    .append("\",")

                    .append("\"dateDebut\":\"")
                    .append(tache.getDateDebut())
                    .append("\",")

                    .append("\"dateFin\":\"")
                    .append(tache.getDateFin())
                    .append("\"")

                    .append("}")

                    .append("}");
        }

        sb.append("]");

        model.addAttribute("eventsJson", sb.toString());

        return "calendrier";
    }

    private String escape(String s) {

        if (s == null) {
            return "";
        }

        return s.replace("\\", "\\\\")
                .replace("\"", "\\\"")
                .replace("\n", " ")
                .replace("\r", "");
    }
}