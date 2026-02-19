package com.inatec.courseservice.entity;

import jakarta.persistence.*;
import lombok.Data;
import java.time.LocalDateTime;

@Entity
@Data
@Table(name = "blocs_image")
public class BlocImage {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @ManyToOne
    @JoinColumn(name = "element_id")
    private ElementCours element;
    
    @Column(nullable = false, length = 1000)
    private String url;
    
    private String titre;
    @Column(length = 1000)
    private String legende;
    private String texteAlternatif;
    private Integer largeur;
    private Integer hauteur;
    private String alignement;
    private Boolean responsive = true;
    private String effet;
    @Column(columnDefinition = "TEXT")
    private String filtres;
    private String lien;
    private Boolean zoomActive = false;
    private LocalDateTime dateCreation;
    private LocalDateTime dateModification;
    
    @PrePersist
    public void prePersist() {
        if (this.dateCreation == null) this.dateCreation = LocalDateTime.now();
        if (this.alignement == null) this.alignement = "Centre";
    }
    
    @PreUpdate
    public void preUpdate() { this.dateModification = LocalDateTime.now(); }
    
    public String obtenirRatio() {
        if (largeur == null || hauteur == null || hauteur == 0) return "Non défini";
        double ratio = (double) largeur / hauteur;
        return String.format("%.2f:1", ratio);
    }
}
