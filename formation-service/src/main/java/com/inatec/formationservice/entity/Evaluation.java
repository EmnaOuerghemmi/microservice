package com.inatec.formationservice.entity;

import jakarta.persistence.*;
import lombok.Data;
import java.time.LocalDateTime;

@Entity
@Data
@Table(name = "evaluations")
public class Evaluation {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String type;
    private String titre;
    @Column(length = 2000)
    private String description;
    private Double note;
    @Column(name = "note_max")
    private Double noteMax;
    @Column(name = "date_evaluation")
    private LocalDateTime dateEvaluation;
    @Column(length = 2000)
    private String commentaire;
    private String statut;
    @Column(name = "participant_id")
    private Long participantId;
    @ManyToOne
    @JoinColumn(name = "session_id")
    private SessionFormation session;
    @Column(name = "evaluateur_id")
    private Long evaluateurId;

    @PrePersist
    protected void onCreate() {
        if (dateEvaluation == null) dateEvaluation = LocalDateTime.now();
        if (statut == null) statut = "En attente";
    }
}
