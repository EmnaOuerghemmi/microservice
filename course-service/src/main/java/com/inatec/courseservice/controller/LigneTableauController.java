package com.inatec.courseservice.controller;

import com.inatec.courseservice.dto.LigneTableauCreateDto;
import com.inatec.courseservice.dto.LigneTableauDto;
import com.inatec.courseservice.service.LigneTableauService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/lignes-tableau")
public class LigneTableauController {

    private final LigneTableauService ligneService;

    public LigneTableauController(LigneTableauService ligneService) {
        this.ligneService = ligneService;
    }

    @GetMapping
    public ResponseEntity<List<LigneTableauDto>> getAllLignes() {
        return ResponseEntity.ok(ligneService.getAllLignes());
    }

    @GetMapping("/{id}")
    public ResponseEntity<LigneTableauDto> getLigneById(@PathVariable Long id) {
        return ResponseEntity.ok(ligneService.getLigneById(id));
    }

    @GetMapping("/tableau/{tableauId}")
    public ResponseEntity<List<LigneTableauDto>> getLignesByTableau(@PathVariable Long tableauId) {
        return ResponseEntity.ok(ligneService.getLignesByTableau(tableauId));
    }

    @GetMapping("/tableau/{tableauId}/epinglees")
    public ResponseEntity<List<LigneTableauDto>> getLignesEpinglees(@PathVariable Long tableauId) {
        return ResponseEntity.ok(ligneService.getLignesEpinglees(tableauId));
    }

    @PutMapping("/{id}/epingler")
    @PreAuthorize("hasAnyRole('ADMIN', 'FORMATEUR')")
    public ResponseEntity<LigneTableauDto> basculerEpinglage(@PathVariable Long id) {
        return ResponseEntity.ok(ligneService.basculerEpinglage(id));
    }

    @PostMapping
    @PreAuthorize("hasAnyRole('ADMIN', 'FORMATEUR')")
    public ResponseEntity<LigneTableauDto> createLigne(@RequestBody LigneTableauCreateDto createDto) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(ligneService.createLigne(createDto));
    }

    @PutMapping("/{id}")
    @PreAuthorize("hasAnyRole('ADMIN', 'FORMATEUR')")
    public ResponseEntity<LigneTableauDto> updateLigne(@PathVariable Long id,
                                                       @RequestBody LigneTableauCreateDto updateDto) {
        return ResponseEntity.ok(ligneService.updateLigne(id, updateDto));
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<Void> deleteLigne(@PathVariable Long id) {
        ligneService.deleteLigne(id);
        return ResponseEntity.noContent().build();
    }
}
