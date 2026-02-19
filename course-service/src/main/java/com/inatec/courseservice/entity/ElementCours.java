package com.inatec.courseservice.entity;

import jakarta.persistence.*;
import lombok.Data;
import java.time.LocalDateTime;

@Entity
@Data
@Table(name = "elements_cours")
public class ElementCours {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @ManyToOne
    @JoinColumn(name = "module_id")
    private ModuleCours module;
    
    @Column(nullable = false)
    private String type;
    
    private Integer ordre;
    
    @Column(columnDefinition = "TEXT")
    private String contenu;
    
    @Column(columnDefinition = "TEXT")
    private String style;
    
    @Column(columnDefinition = "TEXT")
    private String config;
    
    private Boolean visible = true;
    private String alignement;
    private Integer largeur;
    private Integer hauteur;
    
    @Column(columnDefinition = "TEXT")
    private String animation;
    
    private LocalDateTime dateCreation;
    private LocalDateTime dateModification;
    
    @PrePersist
    public void prePersist() {
        if (this.dateCreation == null) this.dateCreation = LocalDateTime.now();
        if (this.alignement == null) this.alignement = "Gauche";
    }
    
    @PreUpdate
    public void preUpdate() {
        this.dateModification = LocalDateTime.now();
    }
    
    public ElementCours dupliquer() {
        ElementCours copie = new ElementCours();
        copie.setModule(this.module);
        copie.setType(this.type);
        copie.setOrdre(this.ordre != null ? this.ordre + 1 : null);
        copie.setContenu(this.contenu);
        copie.setStyle(this.style);
        copie.setConfig(this.config);
        copie.setVisible(this.visible);
        copie.setAlignement(this.alignement);
        copie.setLargeur(this.largeur);
        copie.setHauteur(this.hauteur);
        copie.setAnimation(this.animation);
        return copie;
    }
}
