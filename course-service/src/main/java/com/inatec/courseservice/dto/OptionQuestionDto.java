package com.inatec.courseservice.dto;

import lombok.Data;

@Data
public class OptionQuestionDto {
    private Long id;
    private Long questionId;
    private String questionEnonce;
    private String texte;
    private Boolean correcte;
    private String feedback;
    private String image;
    private Integer ordre;
}
