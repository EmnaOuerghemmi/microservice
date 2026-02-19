package com.inatec.courseservice.entity;

import jakarta.persistence.*;
import lombok.Data;
import java.time.LocalDateTime;

@Entity
@Data
@Table(name = "lignes_tableau")
public class LigneTableau {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @ManyToOne
    @JoinColumn(name = "tableau_id")
    private TableauInteractif tableau;
    
    private Integer ordre;
    
    @Column(columnDefinition = "TEXT")
    private String cellules;
    
    private String couleur;
    private Boolean epinglee = false;
    
    @Column(columnDefinition = "TEXT")
    private String tags;
    
    private LocalDateTime dateCreation;
    private LocalDateTime dateModification;
    
    @PrePersist
    public void prePersist() {
        if (this.dateCreation == null) this.dateCreation = LocalDateTime.now();
    }
    
    @PreUpdate
    public void preUpdate() { this.dateModification = LocalDateTime.now(); }
    
    public String obtenirCellule(Long colonneId) {
        if (cellules == null || cellules.isEmpty()) return null;
        return "Cellule colonne " + colonneId;
    }
    
    public void basculerEpinglage() { this.epinglee = !this.epinglee; }
}
