package com.inatec.courseservice.dto;

import lombok.Data;

@Data
public class ModuleCoursDto {
    private Long id;
    private Long coursId;
    private String coursTitre;
    private String titre;
    private String description;
    private Integer ordre;
    private Integer dureeEstimee;
    private String couleur;
    private String icone;
    private String chargeEstimee;
}
