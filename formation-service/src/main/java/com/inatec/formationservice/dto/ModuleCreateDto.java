package com.inatec.formationservice.dto;
import lombok.Data;
@Data
public class ModuleCreateDto {
    private String titre;
    private String description;
    private Integer duree;
    private Integer ordreAffichage;
    private String objectifs;
    private Long formationId;
}
