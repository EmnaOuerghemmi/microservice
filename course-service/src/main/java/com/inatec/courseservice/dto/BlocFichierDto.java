package com.inatec.courseservice.dto;

import lombok.Data;
import java.time.LocalDateTime;

@Data
public class BlocFichierDto {
    private Long id;
    private Long elementId;
    private String url;
    private String nom;
    private String type;
    private Long taille;
    private String description;
    private String icone;
    private Boolean telechargeable;
    private Boolean previsualisation;
    private Integer nombreTelechargements;
    private String tailleFormatee;
    private LocalDateTime dateCreation;
    private LocalDateTime dateModification;
}
