package com.inatec.courseservice.entity;

import jakarta.persistence.*;
import lombok.Data;
import java.time.LocalDateTime;
import java.util.List;

@Entity
@Data
@Table(name = "cours_formateur")
public class CoursFormateur {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @Column(name = "formateur_id")
    private Long formateurId;
    
    @Column(nullable = false)
    private String titre;
    
    @Column(length = 2000)
    private String description;
    
    @Column(columnDefinition = "TEXT")
    private String objectifs;
    
    @Column(length = 1000)
    private String prerequis;
    
    private String niveau;
    
    @Column(name = "duree_totale")
    private Integer dureeTotale;
    
    private String visibilite;
    private String statut;
    
    @Column(columnDefinition = "TEXT")
    private String tags;
    
    private String template;
    
    @Column(name = "couleur_theme")
    private String couleurTheme;
    
    @Column(name = "image_couverture")
    private String imageCouverture;
    
    @Column(name = "date_creation")
    private LocalDateTime dateCreation;
    
    @Column(name = "date_modification")
    private LocalDateTime dateModification;
    
    @OneToMany(mappedBy = "cours", cascade = CascadeType.ALL)
    private List<ModuleCours> modules;
    
    @PrePersist
    protected void onCreate() {
        if (dateCreation == null) dateCreation = LocalDateTime.now();
        if (statut == null) statut = "Brouillon";
        if (visibilite == null) visibilite = "Privé";
    }
    
    @PreUpdate
    protected void onUpdate() {
        dateModification = LocalDateTime.now();
    }
}
