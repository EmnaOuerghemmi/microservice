package com.inatec.billingservice.dto;

import lombok.Data;
import java.math.BigDecimal;
import java.time.LocalDate;

@Data
public class LigneFactureDto {
    private Long id;
    private Long factureId;
    private String factureNumero;
    private String description;
    private LocalDate datePrestation;
    private Float heures;
    private BigDecimal tauxHoraire;
    private BigDecimal montant;
    private String typePrestation;
    private String reference;
}
