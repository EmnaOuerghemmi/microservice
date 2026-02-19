package com.inatec.formateurservice.dto;

import lombok.Data;
import java.time.LocalTime;

@Data
public class DisponibiliteFormateurCreateDto {
    private Long formateurId;
    private String jourSemaine;
    private LocalTime heureDebut;
    private LocalTime heureFin;
    private String typeDisponibilite;
    private String commentaire;
}
