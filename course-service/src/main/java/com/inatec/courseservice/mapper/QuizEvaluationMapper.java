package com.inatec.courseservice.mapper;

import com.inatec.courseservice.dto.QuizEvaluationDto;
import com.inatec.courseservice.entity.QuizEvaluation;
import org.springframework.stereotype.Component;

@Component
public class QuizEvaluationMapper {
    public QuizEvaluationDto toDto(QuizEvaluation entity) {
        QuizEvaluationDto dto = new QuizEvaluationDto();
        dto.setId(entity.getId());
        dto.setActiviteId(entity.getActivite() != null ? entity.getActivite().getId() : null);
        dto.setActiviteTitre(entity.getActivite() != null ? entity.getActivite().getTitre() : null);
        dto.setTitre(entity.getTitre());
        dto.setDescription(entity.getDescription());
        dto.setDureeLimite(entity.getDureeLimite());
        dto.setTentativesAutorisees(entity.getTentativesAutorisees());
        dto.setNotation(entity.getNotation());
        dto.setDesign(entity.getDesign());
        dto.setMedia(entity.getMedia());
        dto.setNotePassage(entity.getNotePassage());
        dto.setAfficherCorrection(entity.getAfficherCorrection());
        dto.setStatistiques(entity.genererStatistiques());
        return dto;
    }
}
