package com.inatec.courseservice.service;

import com.inatec.courseservice.dto.QuestionQuizCreateDto;
import com.inatec.courseservice.dto.QuestionQuizDto;
import com.inatec.courseservice.entity.QuestionQuiz;
import com.inatec.courseservice.entity.QuizEvaluation;
import com.inatec.courseservice.mapper.QuestionQuizMapper;
import com.inatec.courseservice.repository.QuestionQuizRepository;
import com.inatec.courseservice.repository.QuizEvaluationRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class QuestionQuizServiceImpl implements QuestionQuizService {

    private final QuestionQuizRepository questionRepository;
    private final QuizEvaluationRepository quizRepository;
    private final QuestionQuizMapper questionMapper;

    public QuestionQuizServiceImpl(QuestionQuizRepository questionRepository,
                                  QuizEvaluationRepository quizRepository,
                                  QuestionQuizMapper questionMapper) {
        this.questionRepository = questionRepository;
        this.quizRepository = quizRepository;
        this.questionMapper = questionMapper;
    }

    @Override
    public List<QuestionQuizDto> getAllQuestions() {
        return questionRepository.findAll().stream()
                .map(questionMapper::toDto)
                .collect(Collectors.toList());
    }

    @Override
    public QuestionQuizDto getQuestionById(Long id) {
        QuestionQuiz question = questionRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Question non trouvée avec l'id: " + id));
        return questionMapper.toDto(question);
    }

    @Override
    public List<QuestionQuizDto> getQuestionsByQuiz(Long quizId) {
        return questionRepository.findByQuizIdOrderByOrdreAsc(quizId).stream()
                .map(questionMapper::toDto)
                .collect(Collectors.toList());
    }

    @Override
    public List<QuestionQuizDto> getQuestionsByType(String type) {
        return questionRepository.findByType(type).stream()
                .map(questionMapper::toDto)
                .collect(Collectors.toList());
    }

    @Override
    public QuestionQuizDto createQuestion(QuestionQuizCreateDto createDto) {
        QuestionQuiz question = new QuestionQuiz();
        question.setEnonce(createDto.getEnonce());
        question.setType(createDto.getType());
        question.setPoints(createDto.getPoints());
        question.setMedia(createDto.getMedia());
        question.setDifficulte(createDto.getDifficulte());
        question.setOrdre(createDto.getOrdre());
        question.setExplication(createDto.getExplication());

        if (createDto.getQuizId() != null) {
            QuizEvaluation quiz = quizRepository.findById(createDto.getQuizId())
                    .orElseThrow(() -> new RuntimeException("Quiz non trouvé"));
            question.setQuiz(quiz);
        }

        QuestionQuiz saved = questionRepository.save(question);
        return questionMapper.toDto(saved);
    }

    @Override
    public QuestionQuizDto updateQuestion(Long id, QuestionQuizCreateDto updateDto) {
        QuestionQuiz question = questionRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Question non trouvée avec l'id: " + id));

        question.setEnonce(updateDto.getEnonce());
        question.setType(updateDto.getType());
        question.setPoints(updateDto.getPoints());
        question.setMedia(updateDto.getMedia());
        question.setDifficulte(updateDto.getDifficulte());
        question.setOrdre(updateDto.getOrdre());
        question.setExplication(updateDto.getExplication());

        if (updateDto.getQuizId() != null) {
            QuizEvaluation quiz = quizRepository.findById(updateDto.getQuizId())
                    .orElseThrow(() -> new RuntimeException("Quiz non trouvé"));
            question.setQuiz(quiz);
        }

        QuestionQuiz updated = questionRepository.save(question);
        return questionMapper.toDto(updated);
    }

    @Override
    public void deleteQuestion(Long id) {
        questionRepository.deleteById(id);
    }

    @Override
    public boolean validerReponse(Long questionId, Long optionId) {
        QuestionQuiz question = questionRepository.findById(questionId)
                .orElseThrow(() -> new RuntimeException("Question non trouvée"));
        return question.validerReponse(optionId);
    }
}
