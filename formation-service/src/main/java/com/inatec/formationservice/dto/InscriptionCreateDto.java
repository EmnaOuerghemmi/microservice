package com.inatec.formationservice.dto;
import lombok.Data;
@Data
public class InscriptionCreateDto {
    private String statut;
    private String commentaire;
    private Long participantId;
    private Long sessionId;
}
