package com.inatec.courseservice.dto;

import lombok.Data;
import java.time.LocalDateTime;

@Data
public class BlocImageDto {
    private Long id;
    private Long elementId;
    private String url;
    private String titre;
    private String legende;
    private String texteAlternatif;
    private Integer largeur;
    private Integer hauteur;
    private String alignement;
    private Boolean responsive;
    private String effet;
    private String filtres;
    private String lien;
    private Boolean zoomActive;
    private String ratio;
    private LocalDateTime dateCreation;
    private LocalDateTime dateModification;
}
