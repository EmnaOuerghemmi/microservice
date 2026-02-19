package com.inatec.courseservice.entity;

import jakarta.persistence.*;
import lombok.Data;
import java.time.LocalDateTime;

@Entity
@Data
@Table(name = "blocs_quote")
public class BlocQuote {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @ManyToOne
    @JoinColumn(name = "element_id")
    private ElementCours element;
    
    @Column(columnDefinition = "TEXT", nullable = false)
    private String citation;
    
    private String auteur;
    private String source;
    private String style;
    private String couleur;
    private String icone;
    private String alignement;
    private Integer taille;
    private Boolean italique = true;
    private LocalDateTime dateCreation;
    private LocalDateTime dateModification;
    
    @PrePersist
    public void prePersist() {
        if (this.dateCreation == null) this.dateCreation = LocalDateTime.now();
        if (this.alignement == null) this.alignement = "Gauche";
        if (this.style == null) this.style = "Classique";
    }
    
    @PreUpdate
    public void preUpdate() { this.dateModification = LocalDateTime.now(); }
    
    public String obtenirCitationComplete() {
        StringBuilder result = new StringBuilder();
        result.append("« ").append(citation).append(" »");
        if (auteur != null && !auteur.isEmpty()) result.append(" - ").append(auteur);
        if (source != null && !source.isEmpty()) result.append(", ").append(source);
        return result.toString();
    }
}
