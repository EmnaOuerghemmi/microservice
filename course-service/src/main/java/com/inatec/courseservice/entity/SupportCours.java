package com.inatec.courseservice.entity;

import jakarta.persistence.*;
import lombok.Data;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
@Data
@Table(name = "supports_cours")
public class SupportCours {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @ManyToOne
    @JoinColumn(name = "cours_id")
    private CoursFormateur cours;
    
    @Column(nullable = false, length = 500)
    private String titre;
    
    @Column(columnDefinition = "TEXT")
    private String contenu;
    
    private String typeSupport;
    private String urlFichier;
    private String format;
    private Long tailleFichier;
    private String version;
    private LocalDate datePublication;
    private LocalDate dateModification;
    private Boolean interactif = false;
    private Boolean telecharable = true;
    @Column(length = 1000)
    private String description;
    private Integer ordre;
    private LocalDateTime dateCreation;
    
    @PrePersist
    public void prePersist() {
        if (this.dateCreation == null) this.dateCreation = LocalDateTime.now();
        if (this.datePublication == null) this.datePublication = LocalDate.now();
    }
    
    @PreUpdate
    public void preUpdate() { this.dateModification = LocalDate.now(); }
    
    public String obtenirTailleFormatee() {
        if (tailleFichier == null) return "N/A";
        if (tailleFichier < 1024) return tailleFichier + " o";
        else if (tailleFichier < 1024 * 1024) return String.format("%.2f Ko", tailleFichier / 1024.0);
        else return String.format("%.2f Mo", tailleFichier / (1024.0 * 1024.0));
    }
}
