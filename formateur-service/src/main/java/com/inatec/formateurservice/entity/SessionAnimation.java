package com.inatec.formateurservice.entity;

import jakarta.persistence.*;
import lombok.Data;
import java.time.LocalDate;
import java.time.LocalTime;

@Entity
@Data
@Table(name = "sessions_animation")
public class SessionAnimation {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "formateur_id")
    private Formateur formateur;

    @Column(name = "module_id")
    private Long moduleId;

    @Column(nullable = false)
    private LocalDate dateSession;

    private LocalTime heureDebut;
    private LocalTime heureFin;
    private Float nombreHeures;
    private String typeSession;
    private String salle;
    private String lienVisio;

    @Column(columnDefinition = "TEXT")
    private String participants;

    private Integer nombreParticipants;
    private String statut;

    @Column(length = 2000)
    private String commentaire;

    @Column(length = 2000)
    private String compteRendu;

    @PrePersist
    public void prePersist() {
        if (statut == null) statut = "Planifiée";
        calculerNombreHeures();
    }

    @PreUpdate
    public void preUpdate() {
        calculerNombreHeures();
    }

    public void calculerNombreHeures() {
        if (heureDebut != null && heureFin != null) {
            long minutes = java.time.Duration.between(heureDebut, heureFin).toMinutes();
            this.nombreHeures = minutes / 60.0f;
        }
    }
}
