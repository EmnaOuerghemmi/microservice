package com.inatec.formateurservice.dto;

import lombok.Data;
import java.time.LocalDateTime;

@Data
public class EvenementCalendrierDto {
    private Long id;
    private Long calendrierId;
    private String calendarierNom;
    private String titre;
    private String description;
    private LocalDateTime dateDebut;
    private LocalDateTime dateFin;
    private Long dureeMinutes;
    private String type;
    private String lieu;
    private String lienVisio;
    private String participants;
    private String couleur;
    private Boolean journeeComplete;
    private Boolean recurrent;
    private String recurrence;
    private Integer rappelMinutes;
    private String statut;
    private Boolean enCours;
    private String notes;
    private LocalDateTime dateCreation;
    private LocalDateTime dateModification;
}
