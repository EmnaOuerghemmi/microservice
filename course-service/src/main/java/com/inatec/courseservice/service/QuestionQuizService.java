package com.inatec.courseservice.service;

import com.inatec.courseservice.dto.QuestionQuizCreateDto;
import com.inatec.courseservice.dto.QuestionQuizDto;

import java.util.List;

public interface QuestionQuizService {
    List<QuestionQuizDto> getAllQuestions();
    QuestionQuizDto getQuestionById(Long id);
    List<QuestionQuizDto> getQuestionsByQuiz(Long quizId);
    List<QuestionQuizDto> getQuestionsByType(String type);
    QuestionQuizDto createQuestion(QuestionQuizCreateDto createDto);
    QuestionQuizDto updateQuestion(Long id, QuestionQuizCreateDto updateDto);
    void deleteQuestion(Long id);
    boolean validerReponse(Long questionId, Long optionId);
}
