package com.inatec.courseservice.dto;

import lombok.Data;

@Data
public class FormuleCreateDto {
    private Long tableauId;
    private String expression;
    private String celluleCible;
    private String cellulesReferentes;
    private String typeResultat;
    private Boolean actif;
}
