package com.inatec.courseservice.dto;

import lombok.Data;

@Data
public class CoursFormateurCreateDto {
    private Long formateurId;
    private String titre;
    private String description;
    private String objectifs;
    private String prerequis;
    private String niveau;
    private Integer dureeTotale;
    private String visibilite;
    private String statut;
    private String tags;
    private String template;
    private String couleurTheme;
    private String imageCouverture;
}
