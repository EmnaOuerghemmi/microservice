package com.inatec.courseservice.dto;

import lombok.Data;
import java.time.LocalDateTime;

@Data
public class BlocQuoteDto {
    private Long id;
    private Long elementId;
    private String citation;
    private String auteur;
    private String source;
    private String style;
    private String couleur;
    private String icone;
    private String alignement;
    private Integer taille;
    private Boolean italique;
    private String citationComplete;
    private LocalDateTime dateCreation;
    private LocalDateTime dateModification;
}
