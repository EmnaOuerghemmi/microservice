package com.inatec.billingservice.dto;

import lombok.Data;
import java.math.BigDecimal;
import java.time.LocalDate;

@Data
public class FactureFormateurDto {
    private Long id;
    private Long formateurId;
    private String formateurNom;
    private String numeroFacture;
    private String periode;
    private LocalDate dateDebut;
    private LocalDate dateFin;
    private LocalDate dateEmission;
    private LocalDate dateEcheance;
    private Float heuresRealisees;
    private BigDecimal montantHT;
    private BigDecimal montantTVA;
    private BigDecimal montantTTC;
    private String statut;
    private String commentaire;
}
