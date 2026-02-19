package com.inatec.formateurservice.dto;

import lombok.Data;

@Data
public class CalendrierFormateurCreateDto {
    private Long formateurId;
    private String nom;
    private String description;
    private String type;
    private String couleur;
    private String preferences;
    private Boolean partage;
    private Boolean notificationsActives;
}
