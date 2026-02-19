package com.inatec.formationservice.dto;
import lombok.Data;
import java.time.LocalDateTime;
@Data
public class EvaluationCreateDto {
    private String type;
    private String titre;
    private String description;
    private Double note;
    private Double noteMax;
    private LocalDateTime dateEvaluation;
    private String commentaire;
    private String statut;
    private Long participantId;
    private Long sessionId;
    private Long evaluateurId;
}
