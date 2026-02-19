package com.inatec.courseservice.mapper;

import com.inatec.courseservice.dto.OptionQuestionDto;
import com.inatec.courseservice.entity.OptionQuestion;
import org.springframework.stereotype.Component;

@Component
public class OptionQuestionMapper {
    public OptionQuestionDto toDto(OptionQuestion entity) {
        OptionQuestionDto dto = new OptionQuestionDto();
        dto.setId(entity.getId());
        dto.setQuestionId(entity.getQuestion() != null ? entity.getQuestion().getId() : null);
        dto.setQuestionEnonce(entity.getQuestion() != null ? entity.getQuestion().getEnonce() : null);
        dto.setTexte(entity.getTexte());
        dto.setCorrecte(entity.getCorrecte());
        dto.setFeedback(entity.getFeedback());
        dto.setImage(entity.getImage());
        dto.setOrdre(entity.getOrdre());
        return dto;
    }
}
