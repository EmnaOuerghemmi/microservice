package com.inatec.formationservice.controller;

import com.inatec.formationservice.dto.PresenceCreateDto;
import com.inatec.formationservice.dto.PresenceDto;
import com.inatec.formationservice.service.PresenceService;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/api/presences")
public class PresenceController {
    private final PresenceService presenceService;
    public PresenceController(PresenceService presenceService) { this.presenceService = presenceService; }
    @GetMapping
    @PreAuthorize("hasAnyRole('ADMIN', 'FORMATEUR')")
    public ResponseEntity<List<PresenceDto>> getAllPresences() { return ResponseEntity.ok(presenceService.getAllPresences()); }
    @GetMapping("/{id}")
    public ResponseEntity<PresenceDto> getPresenceById(@PathVariable Long id) { return ResponseEntity.ok(presenceService.getPresenceById(id)); }
    @GetMapping("/participant/{participantId}")
    public ResponseEntity<List<PresenceDto>> getPresencesByParticipant(@PathVariable Long participantId) { return ResponseEntity.ok(presenceService.getPresencesByParticipant(participantId)); }
    @GetMapping("/session/{sessionId}")
    @PreAuthorize("hasAnyRole('ADMIN', 'FORMATEUR')")
    public ResponseEntity<List<PresenceDto>> getPresencesBySession(@PathVariable Long sessionId) { return ResponseEntity.ok(presenceService.getPresencesBySession(sessionId)); }
    @GetMapping("/date/{date}")
    @PreAuthorize("hasAnyRole('ADMIN', 'FORMATEUR')")
    public ResponseEntity<List<PresenceDto>> getPresencesByDate(@PathVariable @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate date) { return ResponseEntity.ok(presenceService.getPresencesByDate(date)); }
    @GetMapping("/statut/{statut}")
    @PreAuthorize("hasAnyRole('ADMIN', 'FORMATEUR')")
    public ResponseEntity<List<PresenceDto>> getPresencesByStatut(@PathVariable String statut) { return ResponseEntity.ok(presenceService.getPresencesByStatut(statut)); }
    @GetMapping("/session/{sessionId}/date/{date}")
    @PreAuthorize("hasAnyRole('ADMIN', 'FORMATEUR')")
    public ResponseEntity<List<PresenceDto>> getPresencesBySessionAndDate(@PathVariable Long sessionId, @PathVariable @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate date) { return ResponseEntity.ok(presenceService.getPresencesBySessionAndDate(sessionId, date)); }
    @PostMapping
    @PreAuthorize("hasAnyRole('ADMIN', 'FORMATEUR')")
    public ResponseEntity<PresenceDto> createPresence(@RequestBody PresenceCreateDto createDto) { return ResponseEntity.status(HttpStatus.CREATED).body(presenceService.createPresence(createDto)); }
    @PutMapping("/{id}")
    @PreAuthorize("hasAnyRole('ADMIN', 'FORMATEUR')")
    public ResponseEntity<PresenceDto> updatePresence(@PathVariable Long id, @RequestBody PresenceCreateDto updateDto) { return ResponseEntity.ok(presenceService.updatePresence(id, updateDto)); }
    @DeleteMapping("/{id}")
    @PreAuthorize("hasAnyRole('ADMIN', 'FORMATEUR')")
    public ResponseEntity<Void> deletePresence(@PathVariable Long id) { presenceService.deletePresence(id); return ResponseEntity.noContent().build(); }
}
