package com.inatec.courseservice.dto;

import lombok.Data;
import java.time.LocalDateTime;

@Data
public class BlocVideoDto {
    private Long id;
    private Long elementId;
    private String url;
    private String titre;
    private String plateforme;
    private Integer duree;
    private Integer largeur;
    private Integer hauteur;
    private Boolean autoPlay;
    private Boolean loop;
    private Boolean controls;
    private String miniature;
    private String sousTitres;
    private String qualite;
    private String dureeFormatee;
    private LocalDateTime dateCreation;
    private LocalDateTime dateModification;
}
