package com.inatec.courseservice.dto;

import lombok.Data;
import java.time.LocalDateTime;

@Data
public class ElementCoursDto {
    private Long id;
    private Long moduleId;
    private String moduleTitre;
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
    private LocalDateTime dateCreation;
    private LocalDateTime dateModification;
}
