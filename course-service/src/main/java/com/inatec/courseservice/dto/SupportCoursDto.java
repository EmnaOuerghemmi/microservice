package com.inatec.courseservice.dto;

import lombok.Data;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Data
public class SupportCoursDto {
    private Long id;
    private Long coursId;
    private String coursTitre;
    private String titre;
    private String contenu;
    private String typeSupport;
    private String urlFichier;
    private String format;
    private Long tailleFichier;
    private String tailleFormatee;
    private String version;
    private LocalDate datePublication;
    private LocalDate dateModification;
    private Boolean interactif;
    private Boolean telecharable;
    private String description;
    private Integer ordre;
    private LocalDateTime dateCreation;
}
