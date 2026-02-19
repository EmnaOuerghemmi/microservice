package com.inatec.courseservice.entity;

import jakarta.persistence.*;
import lombok.Data;
import java.time.LocalDateTime;

@Entity
@Data
@Table(name = "blocs_texte")
public class BlocTexte {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @ManyToOne
    @JoinColumn(name = "element_id")
    private ElementCours element;
    
    @Column(columnDefinition = "TEXT", nullable = false)
    private String contenu;
    
    private String police;
    private Integer taille;
    private String couleur;
    private String couleurFond;
    private Boolean gras = false;
    private Boolean italique = false;
    private Boolean souligne = false;
    private String alignement;
    private Integer interLigne;
    
    @Column(columnDefinition = "TEXT")
    private String formatage;
    
    private LocalDateTime dateCreation;
    private LocalDateTime dateModification;
    
    @PrePersist
    public void prePersist() {
        if (this.dateCreation == null) this.dateCreation = LocalDateTime.now();
        if (this.police == null) this.police = "Arial";
        if (this.taille == null) this.taille = 14;
        if (this.alignement == null) this.alignement = "Gauche";
    }
    
    @PreUpdate
    public void preUpdate() { this.dateModification = LocalDateTime.now(); }
    
    public int compterMots() {
        if (contenu == null || contenu.isEmpty()) return 0;
        String texteSeul = contenu.replaceAll("<[^>]*>", "").trim();
        if (texteSeul.isEmpty()) return 0;
        return texteSeul.split("\\s+").length;
    }
    
    public String obtenirApercu(int longueur) {
        if (contenu == null || contenu.isEmpty()) return "";
        String texteSeul = contenu.replaceAll("<[^>]*>", "").trim();
        if (texteSeul.length() <= longueur) return texteSeul;
        return texteSeul.substring(0, longueur) + "...";
    }
}
