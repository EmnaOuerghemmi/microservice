package com.inatec.formateurservice.entity;

import jakarta.persistence.*;
import lombok.Data;
import java.time.LocalDate;
import java.util.List;

@Entity
@Data
@Table(name = "formateurs")
public class Formateur {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "utilisateur_id")
    private Long utilisateurId;

    private String specialite;

    @Column(name = "niveau_expertise")
    private String niveauExpertise;

    @Column(name = "tarif_horaire")
    private Float tarifHoraire;

    @Column(name = "type_contrat")
    private String typeContrat;

    @Column(name = "date_embauche")
    private LocalDate dateEmbauche;

    private String statut;

    @Column(length = 2000)
    private String bio;

    @Column(name = "cv_path")
    private String cvPath;

    @Column(name = "preferences_editeur", columnDefinition = "TEXT")
    private String preferencesEditeur;

    @OneToMany(mappedBy = "formateur", cascade = CascadeType.ALL)
    private List<DisponibiliteFormateur> disponibilites;

    public Float calculerCoutSession(Integer heures) {
        if (tarifHoraire != null && heures != null) {
            return tarifHoraire * heures;
        }
        return 0.0f;
    }

    @PrePersist
    protected void onCreate() {
        if (statut == null) statut = "Actif";
        if (dateEmbauche == null) dateEmbauche = LocalDate.now();
    }
}
