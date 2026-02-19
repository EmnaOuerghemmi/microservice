package com.inatec.formationservice.controller;

import com.inatec.formationservice.dto.EvaluationCreateDto;
import com.inatec.formationservice.dto.EvaluationDto;
import com.inatec.formationservice.service.EvaluationService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/evaluations")
public class EvaluationController {
    private final EvaluationService evaluationService;
    public EvaluationController(EvaluationService evaluationService) { this.evaluationService = evaluationService; }
    @GetMapping
    @PreAuthorize("hasAnyRole('ADMIN', 'FORMATEUR')")
    public ResponseEntity<List<EvaluationDto>> getAllEvaluations() { return ResponseEntity.ok(evaluationService.getAllEvaluations()); }
    @GetMapping("/{id}")
    public ResponseEntity<EvaluationDto> getEvaluationById(@PathVariable Long id) { return ResponseEntity.ok(evaluationService.getEvaluationById(id)); }
    @GetMapping("/participant/{participantId}")
    public ResponseEntity<List<EvaluationDto>> getEvaluationsByParticipant(@PathVariable Long participantId) { return ResponseEntity.ok(evaluationService.getEvaluationsByParticipant(participantId)); }
    @GetMapping("/session/{sessionId}")
    @PreAuthorize("hasAnyRole('ADMIN', 'FORMATEUR')")
    public ResponseEntity<List<EvaluationDto>> getEvaluationsBySession(@PathVariable Long sessionId) { return ResponseEntity.ok(evaluationService.getEvaluationsBySession(sessionId)); }
    @GetMapping("/evaluateur/{evaluateurId}")
    @PreAuthorize("hasAnyRole('ADMIN', 'FORMATEUR')")
    public ResponseEntity<List<EvaluationDto>> getEvaluationsByEvaluateur(@PathVariable Long evaluateurId) { return ResponseEntity.ok(evaluationService.getEvaluationsByEvaluateur(evaluateurId)); }
    @GetMapping("/type/{type}")
    public ResponseEntity<List<EvaluationDto>> getEvaluationsByType(@PathVariable String type) { return ResponseEntity.ok(evaluationService.getEvaluationsByType(type)); }
    @GetMapping("/statut/{statut}")
    @PreAuthorize("hasAnyRole('ADMIN', 'FORMATEUR')")
    public ResponseEntity<List<EvaluationDto>> getEvaluationsByStatut(@PathVariable String statut) { return ResponseEntity.ok(evaluationService.getEvaluationsByStatut(statut)); }
    @PostMapping
    @PreAuthorize("hasAnyRole('ADMIN', 'FORMATEUR')")
    public ResponseEntity<EvaluationDto> createEvaluation(@RequestBody EvaluationCreateDto createDto) { return ResponseEntity.status(HttpStatus.CREATED).body(evaluationService.createEvaluation(createDto)); }
    @PutMapping("/{id}")
    @PreAuthorize("hasAnyRole('ADMIN', 'FORMATEUR')")
    public ResponseEntity<EvaluationDto> updateEvaluation(@PathVariable Long id, @RequestBody EvaluationCreateDto updateDto) { return ResponseEntity.ok(evaluationService.updateEvaluation(id, updateDto)); }
    @DeleteMapping("/{id}")
    @PreAuthorize("hasAnyRole('ADMIN', 'FORMATEUR')")
    public ResponseEntity<Void> deleteEvaluation(@PathVariable Long id) { evaluationService.deleteEvaluation(id); return ResponseEntity.noContent().build(); }
}
