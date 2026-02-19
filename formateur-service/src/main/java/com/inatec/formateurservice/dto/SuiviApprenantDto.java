package com.inatec.formateurservice.dto;

import lombok.Data;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Data
public class SuiviApprenantDto {
    private Long id;
    private Long formateurId;
    private String formateurNom;
    private Long apprenantId;
    private String apprenantNom;
    private LocalDate dateSuivi;
    private LocalDateTime dateEntretien;
    private String typeEntretien;
    private String objectifs;
    private String progression;
    private String difficultes;
    private String recommandations;
    private String prochaineAction;
    private LocalDate dateProchainSuivi;
    private String statut;
    private String commentaire;
}
