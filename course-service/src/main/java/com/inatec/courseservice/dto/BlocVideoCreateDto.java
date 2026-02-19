package com.inatec.courseservice.dto;

import lombok.Data;

@Data
public class BlocVideoCreateDto {
    private Long elementId;
    private String url;
    private String titre;
    private String plateforme;
    private Integer duree;
    private Integer largeur;
    private Integer hauteur;
    private Boolean autoPlay;
    private Boolean loop;
    private Boolean controls;
    private String miniature;
    private String sousTitres;
    private String qualite;
}
