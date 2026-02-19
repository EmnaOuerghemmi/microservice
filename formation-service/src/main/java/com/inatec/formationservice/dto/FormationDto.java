package com.inatec.formationservice.dto;
import lombok.Data;
import java.time.LocalDateTime;
@Data
public class FormationDto {
    private Long id;
    private String titre;
    private String description;
    private Integer duree;
    private String niveau;
    private Double prix;
    private Integer nombrePlaces;
    private LocalDateTime dateCreation;
    private Long formateurId;
    private String formateurNom;
}
