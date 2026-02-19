package com.inatec.formateurservice.dto;

import lombok.Data;
import java.time.LocalDate;

@Data
public class FormateurCreateDto {
    private Long utilisateurId;
    private String specialite;
    private String niveauExpertise;
    private Float tarifHoraire;
    private String typeContrat;
    private LocalDate dateEmbauche;
    private String statut;
    private String bio;
    private String cvPath;
    private String preferencesEditeur;
}
