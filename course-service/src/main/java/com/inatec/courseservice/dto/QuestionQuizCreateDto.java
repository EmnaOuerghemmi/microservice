package com.inatec.courseservice.dto;

import lombok.Data;

@Data
public class QuestionQuizCreateDto {
    private Long quizId;
    private String enonce;
    private String type;
    private Float points;
    private String media;
    private String difficulte;
    private Integer ordre;
    private String explication;
}
