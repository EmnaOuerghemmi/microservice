package com.inatec.courseservice.service;

import com.inatec.courseservice.dto.QuizEvaluationCreateDto;
import com.inatec.courseservice.dto.QuizEvaluationDto;
import com.inatec.courseservice.entity.ActivitePedagogique;
import com.inatec.courseservice.entity.QuizEvaluation;
import com.inatec.courseservice.mapper.QuizEvaluationMapper;
import com.inatec.courseservice.repository.ActivitePedagogiqueRepository;
import com.inatec.courseservice.repository.QuizEvaluationRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class QuizEvaluationServiceImpl implements QuizEvaluationService {

    private final QuizEvaluationRepository quizRepository;
    private final ActivitePedagogiqueRepository activiteRepository;
    private final QuizEvaluationMapper quizMapper;

    public QuizEvaluationServiceImpl(QuizEvaluationRepository quizRepository,
                                    ActivitePedagogiqueRepository activiteRepository,
                                    QuizEvaluationMapper quizMapper) {
        this.quizRepository = quizRepository;
        this.activiteRepository = activiteRepository;
        this.quizMapper = quizMapper;
    }

    @Override
    public List<QuizEvaluationDto> getAllQuiz() {
        return quizRepository.findAll().stream()
                .map(quizMapper::toDto)
                .collect(Collectors.toList());
    }

    @Override
    public QuizEvaluationDto getQuizById(Long id) {
        QuizEvaluation quiz = quizRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Quiz non trouvé avec l'id: " + id));
        return quizMapper.toDto(quiz);
    }

    @Override
    public List<QuizEvaluationDto> getQuizByActivite(Long activiteId) {
        return quizRepository.findByActiviteId(activiteId).stream()
                .map(quizMapper::toDto)
                .collect(Collectors.toList());
    }

    @Override
    public QuizEvaluationDto createQuiz(QuizEvaluationCreateDto createDto) {
        QuizEvaluation quiz = new QuizEvaluation();
        quiz.setTitre(createDto.getTitre());
        quiz.setDescription(createDto.getDescription());
        quiz.setDureeLimite(createDto.getDureeLimite());
        quiz.setTentativesAutorisees(createDto.getTentativesAutorisees());
        quiz.setNotation(createDto.getNotation());
        quiz.setDesign(createDto.getDesign());
        quiz.setMedia(createDto.getMedia());
        quiz.setNotePassage(createDto.getNotePassage());
        quiz.setAfficherCorrection(createDto.getAfficherCorrection());

        if (createDto.getActiviteId() != null) {
            ActivitePedagogique activite = activiteRepository.findById(createDto.getActiviteId())
                    .orElseThrow(() -> new RuntimeException("Activité non trouvée"));
            quiz.setActivite(activite);
        }

        QuizEvaluation saved = quizRepository.save(quiz);
        return quizMapper.toDto(saved);
    }

    @Override
    public QuizEvaluationDto updateQuiz(Long id, QuizEvaluationCreateDto updateDto) {
        QuizEvaluation quiz = quizRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Quiz non trouvé avec l'id: " + id));

        quiz.setTitre(updateDto.getTitre());
        quiz.setDescription(updateDto.getDescription());
        quiz.setDureeLimite(updateDto.getDureeLimite());
        quiz.setTentativesAutorisees(updateDto.getTentativesAutorisees());
        quiz.setNotation(updateDto.getNotation());
        quiz.setDesign(updateDto.getDesign());
        quiz.setMedia(updateDto.getMedia());
        quiz.setNotePassage(updateDto.getNotePassage());
        quiz.setAfficherCorrection(updateDto.getAfficherCorrection());

        if (updateDto.getActiviteId() != null) {
            ActivitePedagogique activite = activiteRepository.findById(updateDto.getActiviteId())
                    .orElseThrow(() -> new RuntimeException("Activité non trouvée"));
            quiz.setActivite(activite);
        }

        QuizEvaluation updated = quizRepository.save(quiz);
        return quizMapper.toDto(updated);
    }

    @Override
    public void deleteQuiz(Long id) {
        quizRepository.deleteById(id);
    }
}
