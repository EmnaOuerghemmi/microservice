package com.inatec.formateurservice.dto;

import lombok.Data;
import java.time.LocalDateTime;

@Data
public class CalendrierFormateurDto {
    private Long id;
    private Long formateurId;
    private String formateurNom;
    private String nom;
    private String description;
    private String type;
    private String couleur;
    private String preferences;
    private Boolean partage;
    private Boolean notificationsActives;
    private Integer nombreEvenements;
    private LocalDateTime dateCreation;
}
