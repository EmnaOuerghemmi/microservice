package com.inatec.courseservice.dto;

import lombok.Data;
import java.time.LocalDateTime;

@Data
public class FormuleDto {
    private Long id;
    private Long tableauId;
    private String tableauTitre;
    private String expression;
    private String celluleCible;
    private String cellulesReferentes;
    private String typeResultat;
    private Boolean actif;
    private String erreur;
    private String resultatCalcul;
    private LocalDateTime dateCreation;
    private LocalDateTime dateModification;
}
