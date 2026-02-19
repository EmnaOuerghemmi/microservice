package com.inatec.courseservice.dto;

import lombok.Data;

@Data
public class BlocImageCreateDto {
    private Long elementId;
    private String url;
    private String titre;
    private String legende;
    private String texteAlternatif;
    private Integer largeur;
    private Integer hauteur;
    private String alignement;
    private Boolean responsive;
    private String effet;
    private String filtres;
    private String lien;
    private Boolean zoomActive;
}
