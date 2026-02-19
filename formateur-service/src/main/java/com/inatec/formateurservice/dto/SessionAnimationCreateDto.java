package com.inatec.formateurservice.dto;

import lombok.Data;
import java.time.LocalDate;
import java.time.LocalTime;

@Data
public class SessionAnimationCreateDto {
    private Long formateurId;
    private Long moduleId;
    private LocalDate dateSession;
    private LocalTime heureDebut;
    private LocalTime heureFin;
    private String typeSession;
    private String salle;
    private String lienVisio;
    private String participants;
    private Integer nombreParticipants;
    private String statut;
    private String commentaire;
    private String compteRendu;
}
