package com.inatec.courseservice.dto;

import lombok.Data;

@Data
public class ColonneTableauCreateDto {
    private Long tableauId;
    private String nom;
    private String type;
    private Integer ordre;
    private Integer largeur;
    private String validation;
    private String formatage;
    private Boolean obligatoire;
    private String valeurParDefaut;
    private String options;
}
