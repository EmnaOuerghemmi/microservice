package com.inatec.formateurservice.entity;

import jakarta.persistence.*;
import lombok.Data;
import java.time.LocalDateTime;

@Entity
@Data
@Table(name = "evenements_calendrier")
public class EvenementCalendrier {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "calendrier_id")
    private CalendrierFormateur calendrier;

    @Column(nullable = false, length = 500)
    private String titre;

    @Column(length = 2000)
    private String description;

    @Column(nullable = false)
    private LocalDateTime dateDebut;

    @Column(nullable = false)
    private LocalDateTime dateFin;

    private String type;
    private String lieu;
    private String lienVisio;

    @Column(columnDefinition = "TEXT")
    private String participants;

    private String couleur;
    private Boolean journeeComplete = false;
    private Boolean recurrent = false;

    @Column(columnDefinition = "TEXT")
    private String recurrence;

    private Integer rappelMinutes;
    private String statut;

    @Column(columnDefinition = "TEXT")
    private String notes;

    private LocalDateTime dateCreation;
    private LocalDateTime dateModification;

    @PrePersist
    public void prePersist() {
        if (dateCreation == null) dateCreation = LocalDateTime.now();
        if (statut == null) statut = "Planifié";
    }

    @PreUpdate
    public void preUpdate() {
        dateModification = LocalDateTime.now();
    }

    public long calculerDureeMinutes() {
        if (dateDebut != null && dateFin != null) {
            return java.time.Duration.between(dateDebut, dateFin).toMinutes();
        }
        return 0;
    }

    public boolean estEnCours() {
        LocalDateTime maintenant = LocalDateTime.now();
        return dateDebut != null && dateFin != null && dateDebut.isBefore(maintenant) && dateFin.isAfter(maintenant);
    }
}
