package com.inatec.courseservice.dto;

import lombok.Data;

@Data
public class ActivitePedagogiqueCreateDto {
    private Long moduleId;
    private String type;
    private String titre;
    private String instructions;
    private Integer dureeEstimee;
    private String contenuInteractif;
    private String difficulte;
    private Integer ordre;
}
