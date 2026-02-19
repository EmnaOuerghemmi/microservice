package com.inatec.formationservice.dto;
import lombok.Data;
import java.time.LocalDateTime;
@Data
public class InscriptionDto {
    private Long id;
    private LocalDateTime dateInscription;
    private String statut;
    private LocalDateTime dateConfirmation;
    private String commentaire;
    private Long participantId;
    private String participantNom;
    private String participantEmail;
    private Long sessionId;
    private String sessionFormationTitre;
    private LocalDateTime sessionDateDebut;
}
