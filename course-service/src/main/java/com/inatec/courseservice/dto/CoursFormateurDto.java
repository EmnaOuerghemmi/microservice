package com.inatec.courseservice.dto;

import lombok.Data;
import java.time.LocalDateTime;

@Data
public class CoursFormateurDto {
    private Long id;
    private Long formateurId;
    private String formateurNom;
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
    private LocalDateTime dateCreation;
    private LocalDateTime dateModification;
}
