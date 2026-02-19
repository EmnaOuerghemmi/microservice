package com.inatec.courseservice.dto;

import lombok.Data;

@Data
public class BlocCodeCreateDto {
    private Long elementId;
    private String code;
    private String langage;
    private String titre;
    private String theme;
    private Boolean numerotationLignes;
    private Boolean coloration;
    private Boolean copiable;
    private Boolean executable;
    private String lignesSurlignees;
    private String commentaires;
}
