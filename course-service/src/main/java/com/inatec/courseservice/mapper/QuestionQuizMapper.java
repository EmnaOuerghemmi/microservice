package com.inatec.courseservice.mapper;

import com.inatec.courseservice.dto.QuestionQuizDto;
import com.inatec.courseservice.entity.QuestionQuiz;
import org.springframework.stereotype.Component;

@Component
public class QuestionQuizMapper {
    public QuestionQuizDto toDto(QuestionQuiz entity) {
        QuestionQuizDto dto = new QuestionQuizDto();
        dto.setId(entity.getId());
        dto.setQuizId(entity.getQuiz() != null ? entity.getQuiz().getId() : null);
        dto.setQuizTitre(entity.getQuiz() != null ? entity.getQuiz().getTitre() : null);
        dto.setEnonce(entity.getEnonce());
        dto.setType(entity.getType());
        dto.setPoints(entity.getPoints());
        dto.setMedia(entity.getMedia());
        dto.setDifficulte(entity.getDifficulte());
        dto.setOrdre(entity.getOrdre());
        dto.setExplication(entity.getExplication());
        return dto;
    }
}
