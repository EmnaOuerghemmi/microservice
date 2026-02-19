package com.inatec.formateurservice.entity;

import jakarta.persistence.*;
import lombok.Data;
import java.time.LocalDateTime;

@Entity
@Data
@Table(name = "messagerie_formateur")
public class MessagerieFormateur {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "formateur_id")
    private Formateur formateur;

    @Column(name = "destinataire_id")
    private Long destinataireId;

    @Column(nullable = false, length = 500)
    private String sujet;

    @Column(columnDefinition = "TEXT", nullable = false)
    private String message;

    @Column(nullable = false)
    private LocalDateTime dateEnvoi;

    private LocalDateTime dateLecture;
    private Boolean lu = false;
    private String priorite;
    private String type;

    @ManyToOne
    @JoinColumn(name = "message_parent_id")
    private MessagerieFormateur messageParent;

    @Column(columnDefinition = "TEXT")
    private String pieceJointe;

    private Boolean archive = false;

    @PrePersist
    public void prePersist() {
        if (dateEnvoi == null) dateEnvoi = LocalDateTime.now();
        if (priorite == null) priorite = "Normale";
    }

    public void marquerCommeLu() {
        this.lu = true;
        this.dateLecture = LocalDateTime.now();
    }

    public void archiver() {
        this.archive = true;
    }
}
