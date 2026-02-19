package com.inatec.courseservice.dto;

import lombok.Data;

@Data
public class LigneTableauCreateDto {
    private Long tableauId;
    private Integer ordre;
    private String cellules;
    private String couleur;
    private Boolean epinglee;
    private String tags;
}
