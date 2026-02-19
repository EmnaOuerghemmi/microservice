package com.inatec.courseservice.dto;

import lombok.Data;
import java.time.LocalDate;

@Data
public class SupportCoursCreateDto {
    private Long coursId;
    private String titre;
    private String contenu;
    private String typeSupport;
    private String urlFichier;
    private String format;
    private Long tailleFichier;
    private String version;
    private LocalDate datePublication;
    private Boolean interactif;
    private Boolean telecharable;
    private String description;
    private Integer ordre;
}
