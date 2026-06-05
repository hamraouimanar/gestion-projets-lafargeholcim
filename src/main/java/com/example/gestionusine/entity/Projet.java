package com.example.gestionusine.entity;

import jakarta.persistence.*;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

@Entity
@Table(name = "projets")
public class Projet {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String nom;

    @Column(nullable = false)
    private String type;

    private String description;

    @Column(nullable = false)
    private String statut = "PLANIFIE";

    private String priorite;

    @ManyToOne
    @JoinColumn(name = "chef_projet_id")
    private ChefProjet chefProjet;

    public ChefProjet getChefProjet() { return chefProjet; }
    public void setChefProjet(ChefProjet chefProjet) { this.chefProjet = chefProjet; }

    private String chefDepartement;

    @ManyToMany
    @JoinTable(
        name = "projet_techniciens",
        joinColumns = @JoinColumn(name = "projet_id"),
        inverseJoinColumns = @JoinColumn(name = "technicien_id")
    )
    private Set<Technicien> techniciens = new HashSet<>();

    @ManyToMany
    @JoinTable(
        name = "projet_resources",
        joinColumns = @JoinColumn(name = "projet_id"),
        inverseJoinColumns = @JoinColumn(name = "resource_id")
    )
    private Set<Resource> resources = new HashSet<>();

    // ✅ CORRECTION ICI
    @OneToMany(mappedBy = "projet", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Tache> taches = new ArrayList<>();

    @Column(nullable = false, columnDefinition = "TINYINT(1) DEFAULT 1")
    private boolean actif = true;

    @ManyToMany
    @JoinTable(
        name = "projet_soustraitances",
        joinColumns = @JoinColumn(name = "projet_id"),
        inverseJoinColumns = @JoinColumn(name = "soustraitance_id")
    )
    private Set<Soustraitance> soustraitances = new HashSet<>();

    public Projet() {}

    // GETTERS / SETTERS

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getNom() { return nom; }
    public void setNom(String nom) { this.nom = nom; }

    public String getType() { return type; }
    public void setType(String type) { this.type = type; }

    public String getDescription() { return description; }
    public void setDescription(String d) { this.description = d; }

    public String getStatut() { return statut; }
    public void setStatut(String statut) { this.statut = statut; }

    public String getPriorite() { return priorite; }
    public void setPriorite(String priorite) { this.priorite = priorite; }


    public String getChefDepartement() { return chefDepartement; }
    public void setChefDepartement(String c) { this.chefDepartement = c; }

    public Set<Technicien> getTechniciens() { return techniciens; }
    public void setTechniciens(Set<Technicien> t) { this.techniciens = t; }

    public Set<Resource> getResources() { return resources; }
    public void setResources(Set<Resource> r) { this.resources = r; }

    public List<Tache> getTaches() { return taches; }

  
    public void setTaches(List<Tache> taches) {
        this.taches = taches;

        if (taches != null) {
            for (Tache t : taches) {
                t.setProjet(this); 
            }
        }
    }

   
    public void addTache(Tache tache) {
        taches.add(tache);
        tache.setProjet(this);
    }

    public boolean isActif() { return actif; }
    public void setActif(boolean actif) { this.actif = actif; }

    public Set<Soustraitance> getSoustraitances() { return soustraitances; }
    public void setSoustraitances(Set<Soustraitance> s) { this.soustraitances = s; }
    
    
    
    
    
    
    
    
}