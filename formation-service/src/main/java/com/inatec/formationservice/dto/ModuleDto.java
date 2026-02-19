package com.inatec.formationservice.dto;
import lombok.Data;
import java.time.LocalDateTime;
@Data
public class ModuleDto {
    private Long id;
    private String titre;
    private String description;
    private Integer duree;
    private Integer ordreAffichage;
    private String objectifs;
    private LocalDateTime dateCreation;
    private Long formationId;
    private String formationTitre;
}
