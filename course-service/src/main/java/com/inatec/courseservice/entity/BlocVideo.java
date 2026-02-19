package com.inatec.courseservice.entity;

import jakarta.persistence.*;
import lombok.Data;
import java.time.LocalDateTime;

@Entity
@Data
@Table(name = "blocs_video")
public class BlocVideo {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @ManyToOne
    @JoinColumn(name = "element_id")
    private ElementCours element;
    
    @Column(nullable = false, length = 1000)
    private String url;
    
    private String titre;
    private String plateforme;
    private Integer duree;
    private Integer largeur;
    private Integer hauteur;
    private Boolean autoPlay = false;
    private Boolean loop = false;
    private Boolean controls = true;
    private String miniature;
    @Column(columnDefinition = "TEXT")
    private String sousTitres;
    private String qualite;
    private LocalDateTime dateCreation;
    private LocalDateTime dateModification;
    
    @PrePersist
    public void prePersist() {
        if (this.dateCreation == null) this.dateCreation = LocalDateTime.now();
    }
    
    @PreUpdate
    public void preUpdate() { this.dateModification = LocalDateTime.now(); }
    
    public String obtenirDureeFormatee() {
        if (duree == null || duree == 0) return "Non définie";
        int heures = duree / 3600;
        int minutes = (duree % 3600) / 60;
        int secondes = duree % 60;
        if (heures > 0) return String.format("%dh %02dmin %02ds", heures, minutes, secondes);
        else if (minutes > 0) return String.format("%dmin %02ds", minutes, secondes);
        else return String.format("%ds", secondes);
    }
}
