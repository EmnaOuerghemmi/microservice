package com.inatec.courseservice.dto;

import lombok.Data;
import java.time.LocalDateTime;

@Data
public class LigneTableauDto {
    private Long id;
    private Long tableauId;
    private String tableauTitre;
    private Integer ordre;
    private String cellules;
    private String couleur;
    private Boolean epinglee;
    private String tags;
    private LocalDateTime dateCreation;
    private LocalDateTime dateModification;
}
