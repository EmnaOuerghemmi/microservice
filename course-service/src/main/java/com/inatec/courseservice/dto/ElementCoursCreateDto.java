package com.inatec.courseservice.dto;

import lombok.Data;

@Data
public class ElementCoursCreateDto {
    private Long moduleId;
    private String type;
    private Integer ordre;
    private String contenu;
    private String style;
    private String config;
    private Boolean visible;
    private String alignement;
    private Integer largeur;
    private Integer hauteur;
    private String animation;
}
