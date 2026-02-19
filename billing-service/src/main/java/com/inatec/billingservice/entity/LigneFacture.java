package com.inatec.billingservice.entity;

import jakarta.persistence.*;
import lombok.Data;
import java.math.BigDecimal;
import java.time.LocalDate;

@Entity
@Data
@Table(name = "lignes_facture")
public class LigneFacture {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "facture_id")
    private FactureFormateur facture;

    @Column(nullable = false, length = 1000)
    private String description;

    private LocalDate datePrestation;
    private Float heures;

    @Column(precision = 10, scale = 2)
    private BigDecimal tauxHoraire;

    @Column(precision = 10, scale = 2)
    private BigDecimal montant;

    private String typePrestation;

    @Column(length = 500)
    private String reference;

    public void calculerMontant() {
        if (heures != null && tauxHoraire != null) {
            this.montant = tauxHoraire.multiply(new BigDecimal(heures.toString()));
        }
    }

    @PrePersist
    @PreUpdate
    public void beforeSave() {
        calculerMontant();
    }
}
