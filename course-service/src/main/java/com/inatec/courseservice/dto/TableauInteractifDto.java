package com.inatec.courseservice.dto;

import lombok.Data;
import java.time.LocalDateTime;

@Data
public class TableauInteractifDto {
    private Long id;
    private Long coursId;
    private String coursTitre;
    private String titre;
    private String description;
    private String feuilles;
    private String feuilleActive;
    private Boolean partage;
    private String modeEdition;
    private String styleGlobal;
    private Integer nombreCellules;
    private LocalDateTime dateCreation;
    private LocalDateTime dateModification;
}
