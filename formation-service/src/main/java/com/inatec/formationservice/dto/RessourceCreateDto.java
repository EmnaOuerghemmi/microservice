package com.inatec.formationservice.dto;
import lombok.Data;
@Data
public class RessourceCreateDto {
    private String titre;
    private String description;
    private String type;
    private String url;
    private String cheminFichier;
    private Long taille;
    private Long moduleId;
    private Long auteurId;
}
