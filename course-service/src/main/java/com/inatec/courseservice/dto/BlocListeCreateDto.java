package com.inatec.courseservice.dto;

import lombok.Data;

@Data
public class BlocListeCreateDto {
    private Long elementId;
    private String elements;
    private String type;
    private String stylePuces;
    private String couleur;
    private Boolean imbriquee;
    private String icones;
    private Integer espacement;
    private Integer indentation;
}
