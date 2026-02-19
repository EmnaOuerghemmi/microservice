package com.inatec.formationservice.dto;
import lombok.Data;
import java.time.LocalDate;
import java.time.LocalDateTime;
@Data
public class PresenceDto {
    private Long id;
    private LocalDate date;
    private String statut;
    private String remarque;
    private String heureArrivee;
    private String heureDepart;
    private LocalDateTime dateCreation;
    private Long participantId;
    private String participantNom;
    private Long sessionId;
    private String sessionFormationTitre;
}
