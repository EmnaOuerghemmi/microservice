package com.inatec.courseservice.dto;

import lombok.Data;
import java.time.LocalDateTime;

@Data
public class ColonneTableauDto {
    private Long id;
    private Long tableauId;
    private String tableauTitre;
    private String nom;
    private String type;
    private Integer ordre;
    private Integer largeur;
    private String validation;
    private String formatage;
    private Boolean obligatoire;
    private String valeurParDefaut;
    private String options;
    private LocalDateTime dateCreation;
}
