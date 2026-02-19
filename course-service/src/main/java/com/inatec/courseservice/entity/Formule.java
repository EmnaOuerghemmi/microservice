package com.inatec.courseservice.entity;

import jakarta.persistence.*;
import lombok.Data;
import java.time.LocalDateTime;

@Entity
@Data
@Table(name = "formules")
public class Formule {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @ManyToOne
    @JoinColumn(name = "tableau_id")
    private TableauInteractif tableau;
    
    @Column(nullable = false, length = 1000)
    private String expression;
    
    @Column(nullable = false)
    private String celluleCible;
    
    @Column(columnDefinition = "TEXT")
    private String cellulesReferentes;
    
    private String typeResultat;
    private Boolean actif = true;
    
    @Column(columnDefinition = "TEXT")
    private String erreur;
    
    private LocalDateTime dateCreation;
    private LocalDateTime dateModification;
    
    @PrePersist
    public void prePersist() {
        if (this.dateCreation == null) this.dateCreation = LocalDateTime.now();
    }
    
    @PreUpdate
    public void preUpdate() { this.dateModification = LocalDateTime.now(); }
    
    public String calculer() {
        if (!actif) return "Formule désactivée";
        if (expression == null || expression.isEmpty()) return "Expression vide";
        if (expression.toUpperCase().contains("SOMME")) return "Résultat calculé: SOMME";
        else if (expression.toUpperCase().contains("MOYENNE")) return "Résultat calculé: MOYENNE";
        else if (expression.toUpperCase().contains("SI")) return "Résultat calculé: CONDITION";
        return "Formule: " + expression;
    }
    
    public boolean validerSyntaxe() {
        if (expression == null || expression.isEmpty()) return false;
        if (!expression.startsWith("=")) { this.erreur = "La formule doit commencer par '='"; return false; }
        int ouvrantes = expression.length() - expression.replace("(", "").length();
        int fermantes = expression.length() - expression.replace(")", "").length();
        if (ouvrantes != fermantes) { this.erreur = "Parenthèses non équilibrées"; return false; }
        this.erreur = null;
        return true;
    }
}
