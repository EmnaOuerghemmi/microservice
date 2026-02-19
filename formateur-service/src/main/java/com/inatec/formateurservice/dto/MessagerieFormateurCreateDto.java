package com.inatec.formateurservice.dto;

import lombok.Data;

@Data
public class MessagerieFormateurCreateDto {
    private Long formateurId;
    private Long destinataireId;
    private String sujet;
    private String message;
    private String priorite;
    private String type;
    private Long messageParentId;
    private String pieceJointe;
}
