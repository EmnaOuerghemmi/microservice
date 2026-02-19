package com.inatec.courseservice.dto;

import lombok.Data;
import java.time.LocalDateTime;

@Data
public class BlocCodeDto {
    private Long id;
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
    private Integer nombreLignes;
    private String apercu;
    private LocalDateTime dateCreation;
    private LocalDateTime dateModification;
}
