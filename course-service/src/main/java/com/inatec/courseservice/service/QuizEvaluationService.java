package com.inatec.courseservice.service;

import com.inatec.courseservice.dto.QuizEvaluationCreateDto;
import com.inatec.courseservice.dto.QuizEvaluationDto;

import java.util.List;

public interface QuizEvaluationService {
    List<QuizEvaluationDto> getAllQuiz();
    QuizEvaluationDto getQuizById(Long id);
    List<QuizEvaluationDto> getQuizByActivite(Long activiteId);
    QuizEvaluationDto createQuiz(QuizEvaluationCreateDto createDto);
    QuizEvaluationDto updateQuiz(Long id, QuizEvaluationCreateDto updateDto);
    void deleteQuiz(Long id);
}
