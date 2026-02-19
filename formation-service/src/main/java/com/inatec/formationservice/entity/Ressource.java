package com.inatec.formationservice.entity;

import jakarta.persistence.*;
import lombok.Data;
import java.time.LocalDateTime;

@Entity
@Data
@Table(name = "ressources")
public class Ressource {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(nullable = false)
    private String titre;
    @Column(length = 2000)
    private String description;
    private String type;
    private String url;
    @Column(name = "chemin_fichier")
    private String cheminFichier;
    private Long taille;
    @Column(name = "date_creation")
    private LocalDateTime dateCreation;
    @Column(name = "date_modification")
    private LocalDateTime dateModification;
    @ManyToOne
    @JoinColumn(name = "module_id")
    private Module module;
    @Column(name = "auteur_id")
    private Long auteurId;

    @PrePersist
    protected void onCreate() {
        if (dateCreation == null) dateCreation = LocalDateTime.now();
    }
    @PreUpdate
    protected void onUpdate() {
        dateModification = LocalDateTime.now();
    }
}
