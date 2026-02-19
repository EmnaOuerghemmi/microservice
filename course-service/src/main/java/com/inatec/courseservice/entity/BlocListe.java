package com.inatec.courseservice.entity;

import jakarta.persistence.*;
import lombok.Data;
import java.time.LocalDateTime;

@Entity
@Data
@Table(name = "blocs_liste")
public class BlocListe {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @ManyToOne
    @JoinColumn(name = "element_id")
    private ElementCours element;
    
    @Column(columnDefinition = "TEXT", nullable = false)
    private String elements;
    
    @Column(nullable = false)
    private String type;
    
    private String stylePuces;
    private String couleur;
    private Boolean imbriquee = false;
    @Column(columnDefinition = "TEXT")
    private String icones;
    private Integer espacement;
    private Integer indentation;
    private LocalDateTime dateCreation;
    private LocalDateTime dateModification;
    
    @PrePersist
    public void prePersist() {
        if (this.dateCreation == null) this.dateCreation = LocalDateTime.now();
        if (this.stylePuces == null && "Non-ordonnée".equals(type)) this.stylePuces = "Rond";
    }
    
    @PreUpdate
    public void preUpdate() { this.dateModification = LocalDateTime.now(); }
    
    public int compterElements() {
        if (elements == null || elements.isEmpty()) return 0;
        return elements.split(",").length;
    }
}
