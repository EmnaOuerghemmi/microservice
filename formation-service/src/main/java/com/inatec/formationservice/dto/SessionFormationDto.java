package com.inatec.formationservice.dto;
import lombok.Data;
import java.time.LocalDateTime;
@Data
public class SessionFormationDto {
    private Long id;
    private LocalDateTime dateDebut;
    private LocalDateTime dateFin;
    private String lieu;
    private Integer nombrePlacesDisponibles;
    private String statut;
    private LocalDateTime dateCreation;
    private Long formationId;
    private String formationTitre;
    private Long formateurId;
    private String formateurNom;
}
