package com.inatec.courseservice.entity;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Data
@Table(name = "activites_pedagogiques")
public class ActivitePedagogique {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @ManyToOne
    @JoinColumn(name = "module_id")
    private ModuleCours module;
    
    @Column(nullable = false)
    private String type;
    
    @Column(nullable = false)
    private String titre;
    
    @Column(length = 2000)
    private String instructions;
    
    @Column(name = "duree_estimee")
    private Integer dureeEstimee;
    
    @Column(name = "contenu_interactif", columnDefinition = "TEXT")
    private String contenuInteractif;
    
    private String difficulte;
    private Integer ordre;
    
    public String evaluerComplexite() {
        if (difficulte == null) return "Non évaluée";
        return difficulte + " (" + (dureeEstimee != null ? dureeEstimee + " min" : "durée non définie") + ")";
    }
}
