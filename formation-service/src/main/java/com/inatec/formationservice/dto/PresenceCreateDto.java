package com.inatec.formationservice.dto;
import lombok.Data;
import java.time.LocalDate;
@Data
public class PresenceCreateDto {
    private LocalDate date;
    private String statut;
    private String remarque;
    private String heureArrivee;
    private String heureDepart;
    private Long participantId;
    private Long sessionId;
}
