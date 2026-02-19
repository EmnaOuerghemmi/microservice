package com.inatec.courseservice.entity;

import jakarta.persistence.*;
import lombok.Data;
import java.time.LocalDateTime;

@Entity
@Data
@Table(name = "blocs_fichier")
public class BlocFichier {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @ManyToOne
    @JoinColumn(name = "element_id")
    private ElementCours element;
    
    @Column(nullable = false, length = 1000)
    private String url;
    
    @Column(nullable = false)
    private String nom;
    
    private String type;
    private Long taille;
    @Column(length = 1000)
    private String description;
    private String icone;
    private Boolean telechargeable = true;
    private Boolean previsualisation = false;
    private Integer nombreTelechargements = 0;
    private LocalDateTime dateCreation;
    private LocalDateTime dateModification;
    
    @PrePersist
    public void prePersist() {
        if (this.dateCreation == null) this.dateCreation = LocalDateTime.now();
    }
    
    @PreUpdate
    public void preUpdate() { this.dateModification = LocalDateTime.now(); }
    
    public String obtenirTailleFormatee() {
        if (taille == null || taille == 0) return "0 o";
        if (taille < 1024) return taille + " o";
        else if (taille < 1024 * 1024) return String.format("%.2f Ko", taille / 1024.0);
        else if (taille < 1024 * 1024 * 1024) return String.format("%.2f Mo", taille / (1024.0 * 1024.0));
        else return String.format("%.2f Go", taille / (1024.0 * 1024.0 * 1024.0));
    }
    
    public void incrementerTelechargements() {
        if (this.nombreTelechargements == null) this.nombreTelechargements = 0;
        this.nombreTelechargements++;
    }
}
