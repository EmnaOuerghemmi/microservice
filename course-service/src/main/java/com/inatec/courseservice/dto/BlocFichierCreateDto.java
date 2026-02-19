package com.inatec.courseservice.dto;

import lombok.Data;

@Data
public class BlocFichierCreateDto {
    private Long elementId;
    private String url;
    private String nom;
    private String type;
    private Long taille;
    private String description;
    private String icone;
    private Boolean telechargeable;
    private Boolean previsualisation;
}
