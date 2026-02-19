package com.inatec.formateurservice.dto;

import lombok.Data;
import java.time.LocalTime;

@Data
public class DisponibiliteFormateurDto {
    private Long id;
    private Long formateurId;
    private String formateurNom;
    private String jourSemaine;
    private LocalTime heureDebut;
    private LocalTime heureFin;
    private String typeDisponibilite;
    private String commentaire;
}
