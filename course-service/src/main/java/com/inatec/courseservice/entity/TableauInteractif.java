package com.inatec.courseservice.entity;

import jakarta.persistence.*;
import lombok.Data;
import java.time.LocalDateTime;
import java.util.List;

@Entity
@Data
@Table(name = "tableaux_interactifs")
public class TableauInteractif {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @ManyToOne
    @JoinColumn(name = "cours_id")
    private CoursFormateur cours;
    
    @Column(nullable = false, length = 500)
    private String titre;
    
    @Column(length = 1000)
    private String description;
    
    @OneToMany(mappedBy = "tableau", cascade = CascadeType.ALL)
    private List<ColonneTableau> colonnes;
    
    @OneToMany(mappedBy = "tableau", cascade = CascadeType.ALL)
    private List<LigneTableau> lignes;
    
    @OneToMany(mappedBy = "tableau", cascade = CascadeType.ALL)
    private List<Formule> formules;
    
    @Column(columnDefinition = "TEXT")
    private String feuilles;
    
    private String feuilleActive;
    private Boolean partage = false;
    private String modeEdition;
    
    @Column(columnDefinition = "TEXT")
    private String styleGlobal;
    
    private LocalDateTime dateCreation;
    private LocalDateTime dateModification;
    
    @PrePersist
    public void prePersist() {
        if (this.dateCreation == null) this.dateCreation = LocalDateTime.now();
        if (this.modeEdition == null) this.modeEdition = "Individuel";
    }
    
    @PreUpdate
    public void preUpdate() { this.dateModification = LocalDateTime.now(); }
    
    public int compterCellules() {
        int nombreColonnes = colonnes != null ? colonnes.size() : 0;
        int nombreLignes = lignes != null ? lignes.size() : 0;
        return nombreColonnes * nombreLignes;
    }
}
