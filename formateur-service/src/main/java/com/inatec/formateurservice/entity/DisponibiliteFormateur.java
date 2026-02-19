package com.inatec.formateurservice.entity;

import jakarta.persistence.*;
import lombok.Data;
import java.time.LocalTime;

@Entity
@Data
@Table(name = "disponibilites_formateur")
public class DisponibiliteFormateur {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "formateur_id")
    private Formateur formateur;

    @Column(name = "jour_semaine")
    private String jourSemaine;

    @Column(name = "heure_debut")
    private LocalTime heureDebut;

    @Column(name = "heure_fin")
    private LocalTime heureFin;

    @Column(name = "type_disponibilite")
    private String typeDisponibilite;

    @Column(length = 500)
    private String commentaire;

    public boolean estDisponible(LocalTime heure) {
        if (heureDebut == null || heureFin == null || heure == null) return false;
        return !heure.isBefore(heureDebut) && !heure.isAfter(heureFin) && "Disponible".equals(typeDisponibilite);
    }
}
