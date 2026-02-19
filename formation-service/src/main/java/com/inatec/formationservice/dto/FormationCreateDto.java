package com.inatec.formationservice.dto;
import lombok.Data;
@Data
public class FormationCreateDto {
    private String titre;
    private String description;
    private Integer duree;
    private String niveau;
    private Double prix;
    private Integer nombrePlaces;
    private Long formateurId;
}
