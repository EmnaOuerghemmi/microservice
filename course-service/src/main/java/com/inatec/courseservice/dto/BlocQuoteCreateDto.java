package com.inatec.courseservice.dto;

import lombok.Data;

@Data
public class BlocQuoteCreateDto {
    private Long elementId;
    private String citation;
    private String auteur;
    private String source;
    private String style;
    private String couleur;
    private String icone;
    private String alignement;
    private Integer taille;
    private Boolean italique;
}
