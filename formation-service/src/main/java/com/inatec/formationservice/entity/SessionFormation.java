package com.inatec.formationservice.entity;

import jakarta.persistence.*;
import lombok.Data;
import java.time.LocalDateTime;
import java.util.List;

@Entity
@Data
@Table(name = "sessions_formation")
public class SessionFormation {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(name = "date_debut", nullable = false)
    private LocalDateTime dateDebut;
    @Column(name = "date_fin", nullable = false)
    private LocalDateTime dateFin;
    private String lieu;
    @Column(name = "nombre_places_disponibles")
    private Integer nombrePlacesDisponibles;
    private String statut;
    @Column(name = "date_creation")
    private LocalDateTime dateCreation;
    @ManyToOne
    @JoinColumn(name = "formation_id")
    private Formation formation;
    @Column(name = "formateur_id")
    private Long formateurId;
    @OneToMany(mappedBy = "session", cascade = CascadeType.ALL)
    private List<Inscription> inscriptions;
    @OneToMany(mappedBy = "session", cascade = CascadeType.ALL)
    private List<Presence> presences;

    @PrePersist
    protected void onCreate() {
        if (dateCreation == null) dateCreation = LocalDateTime.now();
        if (statut == null) statut = "Planifiée";
    }
}
