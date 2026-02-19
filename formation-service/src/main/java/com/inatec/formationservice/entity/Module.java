package com.inatec.formationservice.entity;

import jakarta.persistence.*;
import lombok.Data;
import java.time.LocalDateTime;
import java.util.List;

@Entity
@Data
@Table(name = "modules")
public class Module {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(nullable = false)
    private String titre;
    @Column(length = 2000)
    private String description;
    private Integer duree;
    @Column(name = "ordre_affichage")
    private Integer ordreAffichage;
    @Column(length = 2000)
    private String objectifs;
    @Column(name = "date_creation")
    private LocalDateTime dateCreation;
    @ManyToOne
    @JoinColumn(name = "formation_id")
    private Formation formation;
    @OneToMany(mappedBy = "module", cascade = CascadeType.ALL)
    private List<Ressource> ressources;

    @PrePersist
    protected void onCreate() {
        if (dateCreation == null) dateCreation = LocalDateTime.now();
    }
}
