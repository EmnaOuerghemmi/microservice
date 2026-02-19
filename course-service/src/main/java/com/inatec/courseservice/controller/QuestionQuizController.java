package com.inatec.courseservice.controller;

import com.inatec.courseservice.dto.QuestionQuizCreateDto;
import com.inatec.courseservice.dto.QuestionQuizDto;
import com.inatec.courseservice.service.QuestionQuizService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/questions-quiz")
public class QuestionQuizController {

    private final QuestionQuizService questionService;

    public QuestionQuizController(QuestionQuizService questionService) {
        this.questionService = questionService;
    }

    @GetMapping
    public ResponseEntity<List<QuestionQuizDto>> getAllQuestions() {
        return ResponseEntity.ok(questionService.getAllQuestions());
    }

    @GetMapping("/{id}")
    public ResponseEntity<QuestionQuizDto> getQuestionById(@PathVariable Long id) {
        return ResponseEntity.ok(questionService.getQuestionById(id));
    }

    @GetMapping("/quiz/{quizId}")
    public ResponseEntity<List<QuestionQuizDto>> getQuestionsByQuiz(@PathVariable Long quizId) {
        return ResponseEntity.ok(questionService.getQuestionsByQuiz(quizId));
    }

    @GetMapping("/type/{type}")
    public ResponseEntity<List<QuestionQuizDto>> getQuestionsByType(@PathVariable String type) {
        return ResponseEntity.ok(questionService.getQuestionsByType(type));
    }

    @PostMapping
    @PreAuthorize("hasAnyRole('ADMIN', 'FORMATEUR')")
    public ResponseEntity<QuestionQuizDto> createQuestion(@RequestBody QuestionQuizCreateDto createDto) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(questionService.createQuestion(createDto));
    }

    @PutMapping("/{id}")
    @PreAuthorize("hasAnyRole('ADMIN', 'FORMATEUR')")
    public ResponseEntity<QuestionQuizDto> updateQuestion(@PathVariable Long id,
                                                          @RequestBody QuestionQuizCreateDto updateDto) {
        return ResponseEntity.ok(questionService.updateQuestion(id, updateDto));
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasAnyRole('ADMIN', 'FORMATEUR')")
    public ResponseEntity<Void> deleteQuestion(@PathVariable Long id) {
        questionService.deleteQuestion(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/{questionId}/valider/{optionId}")
    public ResponseEntity<Boolean> validerReponse(@PathVariable Long questionId, @PathVariable Long optionId) {
        return ResponseEntity.ok(questionService.validerReponse(questionId, optionId));
    }
}
