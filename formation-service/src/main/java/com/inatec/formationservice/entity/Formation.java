package com.inatec.formationservice.entity;

import jakarta.persistence.*;
import lombok.Data;
import java.time.LocalDateTime;
import java.util.List;

@Entity
@Data
@Table(name = "formations")
public class Formation {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(nullable = false)
    private String titre;
    @Column(length = 2000)
    private String description;
    private Integer duree;
    private String niveau;
    private Double prix;
    @Column(name = "nombre_places")
    private Integer nombrePlaces;
    @Column(name = "date_creation")
    private LocalDateTime dateCreation;
    @Column(name = "formateur_id")
    private Long formateurId;
    @OneToMany(mappedBy = "formation", cascade = CascadeType.ALL)
    private List<Module> modules;
    @OneToMany(mappedBy = "formation", cascade = CascadeType.ALL)
    private List<SessionFormation> sessions;

    @PrePersist
    protected void onCreate() {
        if (dateCreation == null) dateCreation = LocalDateTime.now();
    }
}
