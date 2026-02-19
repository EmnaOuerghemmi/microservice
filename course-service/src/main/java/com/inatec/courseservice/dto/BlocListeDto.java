package com.inatec.courseservice.dto;

import lombok.Data;
import java.time.LocalDateTime;

@Data
public class BlocListeDto {
    private Long id;
    private Long elementId;
    private String elements;
    private String type;
    private String stylePuces;
    private String couleur;
    private Boolean imbriquee;
    private String icones;
    private Integer espacement;
    private Integer indentation;
    private Integer nombreElements;
    private LocalDateTime dateCreation;
    private LocalDateTime dateModification;
}
