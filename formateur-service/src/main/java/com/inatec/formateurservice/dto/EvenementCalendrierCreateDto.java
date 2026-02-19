package com.inatec.formateurservice.dto;

import lombok.Data;
import java.time.LocalDateTime;

@Data
public class EvenementCalendrierCreateDto {
    private Long calendrierId;
    private String titre;
    private String description;
    private LocalDateTime dateDebut;
    private LocalDateTime dateFin;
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
    private String notes;
}
