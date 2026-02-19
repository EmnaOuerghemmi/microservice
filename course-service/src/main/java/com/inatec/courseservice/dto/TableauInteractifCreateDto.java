package com.inatec.courseservice.dto;

import lombok.Data;

@Data
public class TableauInteractifCreateDto {
    private Long coursId;
    private String titre;
    private String description;
    private String feuilles;
    private String feuilleActive;
    private Boolean partage;
    private String modeEdition;
    private String styleGlobal;
}
