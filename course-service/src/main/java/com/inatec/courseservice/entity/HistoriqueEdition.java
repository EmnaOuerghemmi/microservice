package com.inatec.courseservice.entity;

import jakarta.persistence.*;
import lombok.Data;
import java.time.LocalDateTime;

@Entity
@Data
@Table(name = "historique_edition")
public class HistoriqueEdition {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @ManyToOne
    @JoinColumn(name = "cours_id")
    private CoursFormateur cours;
    
    @Column(name = "utilisateur_id")
    private Long utilisateurId;
    
    @Column(nullable = false)
    private String action;
    
    @Column(nullable = false)
    private String entityType;
    
    private Long entityId;
    
    @Column(columnDefinition = "TEXT")
    private String ancienneValeur;
    
    @Column(columnDefinition = "TEXT")
    private String nouvelleValeur;
    
    @Column(length = 1000)
    private String description;
    
    private String version;
    private LocalDateTime dateAction;
    
    @PrePersist
    public void prePersist() {
        if (this.dateAction == null) this.dateAction = LocalDateTime.now();
    }
    
    public String genererResume() {
        StringBuilder resume = new StringBuilder();
        resume.append(action).append(" - ").append(entityType);
        if (entityId != null) resume.append(" #").append(entityId);
        return resume.toString();
    }
    
    public boolean estRecent() {
        if (dateAction == null) return false;
        return dateAction.isAfter(LocalDateTime.now().minusHours(24));
    }
}
