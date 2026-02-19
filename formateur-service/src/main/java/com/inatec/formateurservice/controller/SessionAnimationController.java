package com.inatec.formateurservice.controller;

import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import com.inatec.formateurservice.dto.SessionAnimationCreateDto;
import com.inatec.formateurservice.dto.SessionAnimationDto;
import com.inatec.formateurservice.service.SessionAnimationService;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/api/formateurs/sessions")
public class SessionAnimationController {

    private final SessionAnimationService sessionService;

    public SessionAnimationController(SessionAnimationService sessionService) {
        this.sessionService = sessionService;
    }

    @GetMapping
    public ResponseEntity<List<SessionAnimationDto>> getAllSessions() {
        return ResponseEntity.ok(sessionService.getAllSessions());
    }

    @GetMapping("/{id}")
    public ResponseEntity<SessionAnimationDto> getSessionById(@PathVariable Long id) {
        return ResponseEntity.ok(sessionService.getSessionById(id));
    }

    @GetMapping("/formateur/{formateurId}")
    public ResponseEntity<List<SessionAnimationDto>> getSessionsByFormateur(@PathVariable Long formateurId) {
        return ResponseEntity.ok(sessionService.getSessionsByFormateur(formateurId));
    }

    @GetMapping("/module/{moduleId}")
    public ResponseEntity<List<SessionAnimationDto>> getSessionsByModule(@PathVariable Long moduleId) {
        return ResponseEntity.ok(sessionService.getSessionsByModule(moduleId));
    }

    @GetMapping("/date/{dateSession}")
    public ResponseEntity<List<SessionAnimationDto>> getSessionsByDate(
            @PathVariable @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate dateSession) {
        return ResponseEntity.ok(sessionService.getSessionsByDate(dateSession));
    }

    @GetMapping("/statut/{statut}")
    public ResponseEntity<List<SessionAnimationDto>> getSessionsByStatut(@PathVariable String statut) {
        return ResponseEntity.ok(sessionService.getSessionsByStatut(statut));
    }

    @PostMapping
    public ResponseEntity<SessionAnimationDto> createSession(@RequestBody SessionAnimationCreateDto createDto) {
        return ResponseEntity.ok(sessionService.createSession(createDto));
    }

    @PutMapping("/{id}")
    public ResponseEntity<SessionAnimationDto> updateSession(@PathVariable Long id, @RequestBody SessionAnimationCreateDto updateDto) {
        return ResponseEntity.ok(sessionService.updateSession(id, updateDto));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteSession(@PathVariable Long id) {
        sessionService.deleteSession(id);
        return ResponseEntity.noContent().build();
    }
}
