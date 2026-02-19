package com.inatec.formateurservice.entity;

import jakarta.persistence.*;
import lombok.Data;
import java.time.LocalDateTime;
import java.util.List;

@Entity
@Data
@Table(name = "calendriers_formateur")
public class CalendrierFormateur {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "formateur_id")
    private Formateur formateur;

    @Column(nullable = false, length = 300)
    private String nom;

    @Column(length = 1000)
    private String description;

    private String type;
    private String couleur;

    @Column(columnDefinition = "TEXT")
    private String preferences;

    private Boolean partage = false;
    private Boolean notificationsActives = true;

    @OneToMany(mappedBy = "calendrier", cascade = CascadeType.ALL)
    private List<EvenementCalendrier> evenements;

    private LocalDateTime dateCreation;

    @PrePersist
    public void prePersist() {
        if (dateCreation == null) dateCreation = LocalDateTime.now();
        if (couleur == null) couleur = "#3788d8";
    }

    public int compterEvenements() {
        return evenements != null ? evenements.size() : 0;
    }
}
