package com.inatec.formationservice.controller;

import com.inatec.formationservice.dto.FormationCreateDto;
import com.inatec.formationservice.dto.FormationDto;
import com.inatec.formationservice.service.FormationService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/formations")
public class FormationController {
    private final FormationService formationService;
    public FormationController(FormationService formationService) { this.formationService = formationService; }
    @GetMapping
    public ResponseEntity<List<FormationDto>> getAllFormations() { return ResponseEntity.ok(formationService.getAllFormations()); }
    @GetMapping("/{id}")
    public ResponseEntity<FormationDto> getFormationById(@PathVariable Long id) { return ResponseEntity.ok(formationService.getFormationById(id)); }
    @GetMapping("/formateur/{formateurId}")
    public ResponseEntity<List<FormationDto>> getFormationsByFormateur(@PathVariable Long formateurId) { return ResponseEntity.ok(formationService.getFormationsByFormateur(formateurId)); }
    @GetMapping("/niveau/{niveau}")
    public ResponseEntity<List<FormationDto>> getFormationsByNiveau(@PathVariable String niveau) { return ResponseEntity.ok(formationService.getFormationsByNiveau(niveau)); }
    @PostMapping
    @PreAuthorize("hasAnyRole('ADMIN', 'FORMATEUR')")
    public ResponseEntity<FormationDto> createFormation(@RequestBody FormationCreateDto createDto) { return ResponseEntity.status(HttpStatus.CREATED).body(formationService.createFormation(createDto)); }
    @PutMapping("/{id}")
    @PreAuthorize("hasAnyRole('ADMIN', 'FORMATEUR')")
    public ResponseEntity<FormationDto> updateFormation(@PathVariable Long id, @RequestBody FormationCreateDto updateDto) { return ResponseEntity.ok(formationService.updateFormation(id, updateDto)); }
    @DeleteMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<Void> deleteFormation(@PathVariable Long id) { formationService.deleteFormation(id); return ResponseEntity.noContent().build(); }
}
