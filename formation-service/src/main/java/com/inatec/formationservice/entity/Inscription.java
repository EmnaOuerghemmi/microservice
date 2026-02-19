package com.inatec.formationservice.entity;

import jakarta.persistence.*;
import lombok.Data;
import java.time.LocalDateTime;

@Entity
@Data
@Table(name = "inscriptions")
public class Inscription {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(name = "date_inscription")
    private LocalDateTime dateInscription;
    private String statut;
    @Column(name = "date_confirmation")
    private LocalDateTime dateConfirmation;
    private String commentaire;
    @Column(name = "participant_id")
    private Long participantId;
    @ManyToOne
    @JoinColumn(name = "session_id")
    private SessionFormation session;

    @PrePersist
    protected void onCreate() {
        if (dateInscription == null) dateInscription = LocalDateTime.now();
        if (statut == null) statut = "En attente";
    }
}
