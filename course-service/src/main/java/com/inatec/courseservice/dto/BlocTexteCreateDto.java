package com.inatec.courseservice.dto;

import lombok.Data;

@Data
public class BlocTexteCreateDto {
    private Long elementId;
    private String contenu;
    private String police;
    private Integer taille;
    private String couleur;
    private String couleurFond;
    private Boolean gras;
    private Boolean italique;
    private Boolean souligne;
    private String alignement;
    private Integer interLigne;
    private String formatage;
}
