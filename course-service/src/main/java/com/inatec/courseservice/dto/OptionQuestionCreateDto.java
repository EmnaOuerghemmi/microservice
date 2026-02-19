package com.inatec.courseservice.dto;

import lombok.Data;

@Data
public class OptionQuestionCreateDto {
    private Long questionId;
    private String texte;
    private Boolean correcte;
    private String feedback;
    private String image;
    private Integer ordre;
}
