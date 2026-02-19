package com.inatec.courseservice.controller;

import com.inatec.courseservice.dto.QuizEvaluationCreateDto;
import com.inatec.courseservice.dto.QuizEvaluationDto;
import com.inatec.courseservice.service.QuizEvaluationService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/quiz-evaluations")
public class QuizEvaluationController {

    private final QuizEvaluationService quizService;

    public QuizEvaluationController(QuizEvaluationService quizService) {
        this.quizService = quizService;
    }

    @GetMapping
    public ResponseEntity<List<QuizEvaluationDto>> getAllQuiz() {
        return ResponseEntity.ok(quizService.getAllQuiz());
    }

    @GetMapping("/{id}")
    public ResponseEntity<QuizEvaluationDto> getQuizById(@PathVariable Long id) {
        return ResponseEntity.ok(quizService.getQuizById(id));
    }

    @GetMapping("/activite/{activiteId}")
    public ResponseEntity<List<QuizEvaluationDto>> getQuizByActivite(@PathVariable Long activiteId) {
        return ResponseEntity.ok(quizService.getQuizByActivite(activiteId));
    }

    @PostMapping
    @PreAuthorize("hasAnyRole('ADMIN', 'FORMATEUR')")
    public ResponseEntity<QuizEvaluationDto> createQuiz(@RequestBody QuizEvaluationCreateDto createDto) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(quizService.createQuiz(createDto));
    }

    @PutMapping("/{id}")
    @PreAuthorize("hasAnyRole('ADMIN', 'FORMATEUR')")
    public ResponseEntity<QuizEvaluationDto> updateQuiz(@PathVariable Long id,
                                                        @RequestBody QuizEvaluationCreateDto updateDto) {
        return ResponseEntity.ok(quizService.updateQuiz(id, updateDto));
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasAnyRole('ADMIN', 'FORMATEUR')")
    public ResponseEntity<Void> deleteQuiz(@PathVariable Long id) {
        quizService.deleteQuiz(id);
        return ResponseEntity.noContent().build();
    }
}
