package com.example.gestionusine.entity;

import jakarta.persistence.*;
import java.math.BigDecimal;

@Entity
@Table(name = "soustraitances")
public class Soustraitance {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String prestataire;

    @Column(nullable = false)
    private String typeIntervention;

    @Column(nullable = false)
    private BigDecimal cout;

    @Column(nullable = false)
    private String statut = "EN_COURS";

    public Soustraitance() {}

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getPrestataire() { return prestataire; }
    public void setPrestataire(String p) { this.prestataire = p; }

    public String getTypeIntervention() { return typeIntervention; }
    public void setTypeIntervention(String t) { this.typeIntervention = t; }

    public BigDecimal getCout() { return cout; }
    public void setCout(BigDecimal cout) { this.cout = cout; }

    public String getStatut() { return statut; }
    public void setStatut(String statut) { this.statut = statut; }
}