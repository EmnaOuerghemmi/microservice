package com.inatec.billingservice.entity;

import jakarta.persistence.*;
import lombok.Data;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

@Entity
@Data
@Table(name = "factures_formateur")
public class FactureFormateur {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "formateur_id")
    private Long formateurId;

    @Column(unique = true, nullable = false)
    private String numeroFacture;

    private String periode;

    @Column(nullable = false)
    private LocalDate dateDebut;

    @Column(nullable = false)
    private LocalDate dateFin;

    private LocalDate dateEmission;
    private LocalDate dateEcheance;
    private Float heuresRealisees;
    private BigDecimal montantHT;
    private BigDecimal montantTVA;
    private BigDecimal montantTTC;
    private String statut;

    @Column(length = 1000)
    private String commentaire;

    @OneToMany(mappedBy = "facture", cascade = CascadeType.ALL)
    private List<LigneFacture> lignesFacture;

    @PrePersist
    public void prePersist() {
        if (this.statut == null) {
            this.statut = "En attente";
        }
        if (this.dateEmission == null) {
            this.dateEmission = LocalDate.now();
        }
        if (this.dateEcheance == null) {
            this.dateEcheance = this.dateEmission.plusDays(30);
        }
    }

    public void calculerTotal() {
        if (lignesFacture != null && !lignesFacture.isEmpty()) {
            this.montantHT = lignesFacture.stream()
                    .map(LigneFacture::getMontant)
                    .reduce(BigDecimal.ZERO, BigDecimal::add);
            this.montantTVA = montantHT.multiply(new BigDecimal("0.20"));
            this.montantTTC = montantHT.add(montantTVA);
            this.heuresRealisees = lignesFacture.stream()
                    .map(LigneFacture::getHeures)
                    .reduce(0.0f, Float::sum);
        }
    }
}
