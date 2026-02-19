package com.inatec.courseservice.dto;

import lombok.Data;

@Data
public class HistoriqueEditionCreateDto {
    private Long coursId;
    private Long utilisateurId;
    private String action;
    private String entityType;
    private Long entityId;
    private String ancienneValeur;
    private String nouvelleValeur;
    private String description;
    private String version;
}
