package com.inatec.courseservice.entity;

import jakarta.persistence.*;
import lombok.Data;
import java.time.LocalDateTime;

@Entity
@Data
@Table(name = "colonnes_tableau")
public class ColonneTableau {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @ManyToOne
    @JoinColumn(name = "tableau_id")
    private TableauInteractif tableau;
    
    @Column(nullable = false, length = 200)
    private String nom;
    
    @Column(nullable = false)
    private String type;
    
    private Integer ordre;
    private Integer largeur;
    
    @Column(columnDefinition = "TEXT")
    private String validation;
    
    @Column(columnDefinition = "TEXT")
    private String formatage;
    
    private Boolean obligatoire = false;
    private String valeurParDefaut;
    
    @Column(columnDefinition = "TEXT")
    private String options;
    
    private LocalDateTime dateCreation;
    
    @PrePersist
    public void prePersist() {
        if (this.dateCreation == null) this.dateCreation = LocalDateTime.now();
    }
    
    public boolean validerValeur(String valeur) {
        if (obligatoire && (valeur == null || valeur.isEmpty())) return false;
        switch (type) {
            case "Nombre":
                try { Double.parseDouble(valeur); return true; } catch (NumberFormatException e) { return false; }
            case "Date":
                return valeur != null && valeur.matches("\\d{4}-\\d{2}-\\d{2}");
            case "Case à cocher":
                return "true".equalsIgnoreCase(valeur) || "false".equalsIgnoreCase(valeur);
            default: return true;
        }
    }
}
