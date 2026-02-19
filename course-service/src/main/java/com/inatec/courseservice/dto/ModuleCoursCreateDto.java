package com.inatec.courseservice.dto;

import lombok.Data;

@Data
public class ModuleCoursCreateDto {
    private Long coursId;
    private String titre;
    private String description;
    private Integer ordre;
    private Integer dureeEstimee;
    private String couleur;
    private String icone;
}
