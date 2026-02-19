package com.inatec.courseservice.dto;

import lombok.Data;
import java.time.LocalDateTime;

@Data
public class HistoriqueEditionDto {
    private Long id;
    private Long coursId;
    private String coursTitre;
    private Long utilisateurId;
    private String utilisateurNom;
    private String action;
    private String entityType;
    private Long entityId;
    private String ancienneValeur;
    private String nouvelleValeur;
    private String description;
    private String version;
    private String resume;
    private Boolean recent;
    private LocalDateTime dateAction;
}
