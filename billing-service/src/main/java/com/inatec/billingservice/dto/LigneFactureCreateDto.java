package com.inatec.billingservice.dto;

import lombok.Data;
import java.math.BigDecimal;
import java.time.LocalDate;

@Data
public class LigneFactureCreateDto {
    private Long factureId;
    private String description;
    private LocalDate datePrestation;
    private Float heures;
    private BigDecimal tauxHoraire;
    private String typePrestation;
    private String reference;
}
