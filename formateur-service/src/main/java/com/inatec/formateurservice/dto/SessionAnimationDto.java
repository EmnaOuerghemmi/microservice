package com.inatec.formateurservice.dto;

import lombok.Data;
import java.time.LocalDate;
import java.time.LocalTime;

@Data
public class SessionAnimationDto {
    private Long id;
    private Long formateurId;
    private String formateurNom;
    private Long moduleId;
    private String moduleTitre;
    private LocalDate dateSession;
    private LocalTime heureDebut;
    private LocalTime heureFin;
    private Float nombreHeures;
    private String typeSession;
    private String salle;
    private String lienVisio;
    private String participants;
    private Integer nombreParticipants;
    private String statut;
    private String commentaire;
    private String compteRendu;
}
