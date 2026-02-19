package com.inatec.formationservice.dto;
import lombok.Data;
import java.time.LocalDateTime;
@Data
public class RessourceDto {
    private Long id;
    private String titre;
    private String description;
    private String type;
    private String url;
    private String cheminFichier;
    private Long taille;
    private LocalDateTime dateCreation;
    private LocalDateTime dateModification;
    private Long moduleId;
    private String moduleTitre;
    private Long auteurId;
    private String auteurNom;
}
