package com.inatec.courseservice.dto;

import lombok.Data;
import java.time.LocalDateTime;

@Data
public class BlocTexteDto {
    private Long id;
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
    private Integer nombreMots;
    private String apercu;
    private LocalDateTime dateCreation;
    private LocalDateTime dateModification;
}
