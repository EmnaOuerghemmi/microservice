package com.inatec.formationservice.controller;

import com.inatec.formationservice.dto.InscriptionCreateDto;
import com.inatec.formationservice.dto.InscriptionDto;
import com.inatec.formationservice.service.InscriptionService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/inscriptions")
public class InscriptionController {
    private final InscriptionService inscriptionService;
    public InscriptionController(InscriptionService inscriptionService) { this.inscriptionService = inscriptionService; }
    @GetMapping
    @PreAuthorize("hasAnyRole('ADMIN', 'FORMATEUR')")
    public ResponseEntity<List<InscriptionDto>> getAllInscriptions() { return ResponseEntity.ok(inscriptionService.getAllInscriptions()); }
    @GetMapping("/{id}")
    public ResponseEntity<InscriptionDto> getInscriptionById(@PathVariable Long id) { return ResponseEntity.ok(inscriptionService.getInscriptionById(id)); }
    @GetMapping("/participant/{participantId}")
    public ResponseEntity<List<InscriptionDto>> getInscriptionsByParticipant(@PathVariable Long participantId) { return ResponseEntity.ok(inscriptionService.getInscriptionsByParticipant(participantId)); }
    @GetMapping("/session/{sessionId}")
    @PreAuthorize("hasAnyRole('ADMIN', 'FORMATEUR')")
    public ResponseEntity<List<InscriptionDto>> getInscriptionsBySession(@PathVariable Long sessionId) { return ResponseEntity.ok(inscriptionService.getInscriptionsBySession(sessionId)); }
    @GetMapping("/statut/{statut}")
    @PreAuthorize("hasAnyRole('ADMIN', 'FORMATEUR')")
    public ResponseEntity<List<InscriptionDto>> getInscriptionsByStatut(@PathVariable String statut) { return ResponseEntity.ok(inscriptionService.getInscriptionsByStatut(statut)); }
    @PostMapping
    public ResponseEntity<InscriptionDto> createInscription(@RequestBody InscriptionCreateDto createDto) { return ResponseEntity.status(HttpStatus.CREATED).body(inscriptionService.createInscription(createDto)); }
    @PutMapping("/{id}")
    public ResponseEntity<InscriptionDto> updateInscription(@PathVariable Long id, @RequestBody InscriptionCreateDto updateDto) { return ResponseEntity.ok(inscriptionService.updateInscription(id, updateDto)); }
    @PostMapping("/{id}/confirm")
    @PreAuthorize("hasAnyRole('ADMIN', 'FORMATEUR')")
    public ResponseEntity<InscriptionDto> confirmInscription(@PathVariable Long id) { return ResponseEntity.ok(inscriptionService.confirmInscription(id)); }
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteInscription(@PathVariable Long id) { inscriptionService.deleteInscription(id); return ResponseEntity.noContent().build(); }
}
