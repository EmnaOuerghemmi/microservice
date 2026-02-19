package com.inatec.formationservice.mapper;

import com.inatec.formationservice.client.AuthServiceClient;
import com.inatec.formationservice.dto.EvaluationDto;
import com.inatec.formationservice.dto.UserDto;
import com.inatec.formationservice.entity.Evaluation;
import org.springframework.stereotype.Component;

@Component
public class EvaluationMapper {
    private final AuthServiceClient authServiceClient;
    public EvaluationMapper(AuthServiceClient authServiceClient) {
        this.authServiceClient = authServiceClient;
    }
    public EvaluationDto toDto(Evaluation evaluation) {
        if (evaluation == null) return null;
        EvaluationDto dto = new EvaluationDto();
        dto.setId(evaluation.getId());
        dto.setType(evaluation.getType());
        dto.setTitre(evaluation.getTitre());
        dto.setDescription(evaluation.getDescription());
        dto.setNote(evaluation.getNote());
        dto.setNoteMax(evaluation.getNoteMax());
        dto.setDateEvaluation(evaluation.getDateEvaluation());
        dto.setCommentaire(evaluation.getCommentaire());
        dto.setStatut(evaluation.getStatut());
        dto.setParticipantId(evaluation.getParticipantId());
        if (evaluation.getParticipantId() != null) {
            try {
                UserDto user = authServiceClient.getUserById(evaluation.getParticipantId());
                dto.setParticipantNom(user.getFirstName() + " " + user.getLastName());
            } catch (Exception e) {
                dto.setParticipantNom("N/A");
            }
        }
        if (evaluation.getSession() != null) {
            dto.setSessionId(evaluation.getSession().getId());
            if (evaluation.getSession().getFormation() != null) {
                dto.setSessionFormationTitre(evaluation.getSession().getFormation().getTitre());
            }
        }
        dto.setEvaluateurId(evaluation.getEvaluateurId());
        if (evaluation.getEvaluateurId() != null) {
            try {
                UserDto user = authServiceClient.getUserById(evaluation.getEvaluateurId());
                dto.setEvaluateurNom(user.getFirstName() + " " + user.getLastName());
            } catch (Exception e) {
                dto.setEvaluateurNom("N/A");
            }
        }
        return dto;
    }
}
