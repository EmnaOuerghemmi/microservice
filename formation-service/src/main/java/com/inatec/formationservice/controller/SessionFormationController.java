package com.inatec.formationservice.controller;

import com.inatec.formationservice.dto.SessionFormationCreateDto;
import com.inatec.formationservice.dto.SessionFormationDto;
import com.inatec.formationservice.service.SessionFormationService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/sessions")
public class SessionFormationController {
    private final SessionFormationService sessionService;
    public SessionFormationController(SessionFormationService sessionService) { this.sessionService = sessionService; }
    @GetMapping
    public ResponseEntity<List<SessionFormationDto>> getAllSessions() { return ResponseEntity.ok(sessionService.getAllSessions()); }
    @GetMapping("/{id}")
    public ResponseEntity<SessionFormationDto> getSessionById(@PathVariable Long id) { return ResponseEntity.ok(sessionService.getSessionById(id)); }
    @GetMapping("/formation/{formationId}")
    public ResponseEntity<List<SessionFormationDto>> getSessionsByFormation(@PathVariable Long formationId) { return ResponseEntity.ok(sessionService.getSessionsByFormation(formationId)); }
    @GetMapping("/formateur/{formateurId}")
    public ResponseEntity<List<SessionFormationDto>> getSessionsByFormateur(@PathVariable Long formateurId) { return ResponseEntity.ok(sessionService.getSessionsByFormateur(formateurId)); }
    @GetMapping("/statut/{statut}")
    public ResponseEntity<List<SessionFormationDto>> getSessionsByStatut(@PathVariable String statut) { return ResponseEntity.ok(sessionService.getSessionsByStatut(statut)); }
    @GetMapping("/upcoming")
    public ResponseEntity<List<SessionFormationDto>> getUpcomingSessions() { return ResponseEntity.ok(sessionService.getUpcomingSessions()); }
    @PostMapping
    @PreAuthorize("hasAnyRole('ADMIN', 'FORMATEUR')")
    public ResponseEntity<SessionFormationDto> createSession(@RequestBody SessionFormationCreateDto createDto) { return ResponseEntity.status(HttpStatus.CREATED).body(sessionService.createSession(createDto)); }
    @PutMapping("/{id}")
    @PreAuthorize("hasAnyRole('ADMIN', 'FORMATEUR')")
    public ResponseEntity<SessionFormationDto> updateSession(@PathVariable Long id, @RequestBody SessionFormationCreateDto updateDto) { return ResponseEntity.ok(sessionService.updateSession(id, updateDto)); }
    @DeleteMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<Void> deleteSession(@PathVariable Long id) { sessionService.deleteSession(id); return ResponseEntity.noContent().build(); }
}
