package com.inatec.formateurservice.entity;

import jakarta.persistence.*;
import lombok.Data;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
@Data
@Table(name = "suivi_apprenant")
public class SuiviApprenant {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "formateur_id")
    private Formateur formateur;

    @Column(nullable = false)
    private Long apprenantId;

    private String apprenantNom;
    private String niveauProgression;

    @Column(nullable = false)
    private LocalDate dateSuivi;

    private LocalDateTime dateEntretien;
    private String typeEntretien;

    @Column(columnDefinition = "TEXT")
    private String objectifs;

    @Column(length = 2000)
    private String progression;

    @Column(length = 2000)
    private String difficultes;

    @Column(length = 2000)
    private String recommandations;

    private String prochaineAction;
    private LocalDate dateProchainSuivi;
    private String statut;

    @Column(length = 2000)
    private String commentaire;

    @PrePersist
    public void prePersist() {
        if (statut == null) statut = "En cours";
        if (dateSuivi == null) dateSuivi = LocalDate.now();
    }

    public void programmerProchainSuivi(int joursInterval) {
        this.dateProchainSuivi = LocalDate.now().plusDays(joursInterval);
    }
}
