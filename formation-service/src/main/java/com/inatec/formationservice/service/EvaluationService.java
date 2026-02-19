package com.inatec.formationservice.service;
import com.inatec.formationservice.dto.EvaluationCreateDto;
import com.inatec.formationservice.dto.EvaluationDto;
import java.util.List;
public interface EvaluationService {
    List<EvaluationDto> getAllEvaluations();
    EvaluationDto getEvaluationById(Long id);
    List<EvaluationDto> getEvaluationsByParticipant(Long participantId);
    List<EvaluationDto> getEvaluationsBySession(Long sessionId);
    List<EvaluationDto> getEvaluationsByEvaluateur(Long evaluateurId);
    List<EvaluationDto> getEvaluationsByType(String type);
    List<EvaluationDto> getEvaluationsByStatut(String statut);
    EvaluationDto createEvaluation(EvaluationCreateDto createDto);
    EvaluationDto updateEvaluation(Long id, EvaluationCreateDto updateDto);
    void deleteEvaluation(Long id);
}
