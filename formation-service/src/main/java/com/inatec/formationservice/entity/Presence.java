package com.inatec.formationservice.entity;

import jakarta.persistence.*;
import lombok.Data;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
@Data
@Table(name = "presences")
public class Presence {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private LocalDate date;
    private String statut;
    @Column(length = 1000)
    private String remarque;
    @Column(name = "heure_arrivee")
    private String heureArrivee;
    @Column(name = "heure_depart")
    private String heureDepart;
    @Column(name = "date_creation")
    private LocalDateTime dateCreation;
    @Column(name = "participant_id")
    private Long participantId;
    @ManyToOne
    @JoinColumn(name = "session_id")
    private SessionFormation session;

    @PrePersist
    protected void onCreate() {
        if (dateCreation == null) dateCreation = LocalDateTime.now();
        if (date == null) date = LocalDate.now();
    }
}
