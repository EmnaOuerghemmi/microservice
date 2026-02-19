package com.inatec.courseservice.controller;

import com.inatec.courseservice.dto.CoursFormateurCreateDto;
import com.inatec.courseservice.dto.CoursFormateurDto;
import com.inatec.courseservice.service.CoursFormateurService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/cours-formateur")
public class CoursFormateurController {

    private final CoursFormateurService coursService;

    public CoursFormateurController(CoursFormateurService coursService) {
        this.coursService = coursService;
    }

    @GetMapping
    public ResponseEntity<List<CoursFormateurDto>> getAllCours() {
        return ResponseEntity.ok(coursService.getAllCours());
    }

    @GetMapping("/{id}")
    public ResponseEntity<CoursFormateurDto> getCoursById(@PathVariable Long id) {
        return ResponseEntity.ok(coursService.getCoursById(id));
    }

    @GetMapping("/formateur/{formateurId}")
    public ResponseEntity<List<CoursFormateurDto>> getCoursByFormateur(@PathVariable Long formateurId) {
        return ResponseEntity.ok(coursService.getCoursByFormateur(formateurId));
    }

    @GetMapping("/niveau/{niveau}")
    public ResponseEntity<List<CoursFormateurDto>> getCoursByNiveau(@PathVariable String niveau) {
        return ResponseEntity.ok(coursService.getCoursByNiveau(niveau));
    }

    @GetMapping("/statut/{statut}")
    public ResponseEntity<List<CoursFormateurDto>> getCoursByStatut(@PathVariable String statut) {
        return ResponseEntity.ok(coursService.getCoursByStatut(statut));
    }

    @PostMapping
    @PreAuthorize("hasAnyRole('ADMIN', 'FORMATEUR')")
    public ResponseEntity<CoursFormateurDto> createCours(@RequestBody CoursFormateurCreateDto createDto) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(coursService.createCours(createDto));
    }

    @PutMapping("/{id}")
    @PreAuthorize("hasAnyRole('ADMIN', 'FORMATEUR')")
    public ResponseEntity<CoursFormateurDto> updateCours(@PathVariable Long id,
                                                         @RequestBody CoursFormateurCreateDto updateDto) {
        return ResponseEntity.ok(coursService.updateCours(id, updateDto));
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasAnyRole('ADMIN', 'FORMATEUR')")
    public ResponseEntity<Void> deleteCours(@PathVariable Long id) {
        coursService.deleteCours(id);
        return ResponseEntity.noContent().build();
    }

    @PutMapping("/{id}/publier")
    @PreAuthorize("hasAnyRole('ADMIN', 'FORMATEUR')")
    public ResponseEntity<CoursFormateurDto> publierCours(@PathVariable Long id) {
        return ResponseEntity.ok(coursService.publierCours(id));
    }

    @PutMapping("/{id}/archiver")
    @PreAuthorize("hasAnyRole('ADMIN', 'FORMATEUR')")
    public ResponseEntity<CoursFormateurDto> archiverCours(@PathVariable Long id) {
        return ResponseEntity.ok(coursService.archiverCours(id));
    }

    @PostMapping("/{id}/dupliquer")
    @PreAuthorize("hasAnyRole('ADMIN', 'FORMATEUR')")
    public ResponseEntity<CoursFormateurDto> dupliquerCours(@PathVariable Long id) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(coursService.dupliquerCours(id));
    }
}
