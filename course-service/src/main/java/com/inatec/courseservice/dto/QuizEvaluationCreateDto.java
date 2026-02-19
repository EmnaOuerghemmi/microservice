package com.inatec.courseservice.dto;

import lombok.Data;

@Data
public class QuizEvaluationCreateDto {
    private Long activiteId;
    private String titre;
    private String description;
    private Integer dureeLimite;
    private Integer tentativesAutorisees;
    private String notation;
    private String design;
    private String media;
    private Float notePassage;
    private Boolean afficherCorrection;
}
