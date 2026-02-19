package com.inatec.billingservice.controller;

import com.inatec.billingservice.dto.LigneFactureCreateDto;
import com.inatec.billingservice.dto.LigneFactureDto;
import com.inatec.billingservice.service.LigneFactureService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/lignes-facture")
public class LigneFactureController {

    private final LigneFactureService ligneService;

    public LigneFactureController(LigneFactureService ligneService) {
        this.ligneService = ligneService;
    }

    @GetMapping
    public ResponseEntity<List<LigneFactureDto>> getAllLignes() {
        return ResponseEntity.ok(ligneService.getAllLignes());
    }

    @GetMapping("/{id}")
    public ResponseEntity<LigneFactureDto> getLigneById(@PathVariable Long id) {
        return ResponseEntity.ok(ligneService.getLigneById(id));
    }

    @GetMapping("/facture/{factureId}")
    public ResponseEntity<List<LigneFactureDto>> getLignesByFacture(@PathVariable Long factureId) {
        return ResponseEntity.ok(ligneService.getLignesByFacture(factureId));
    }

    @GetMapping("/type/{typePrestation}")
    public ResponseEntity<List<LigneFactureDto>> getLignesByType(@PathVariable String typePrestation) {
        return ResponseEntity.ok(ligneService.getLignesByType(typePrestation));
    }

    @PostMapping
    @PreAuthorize("hasAnyRole('ADMIN', 'FORMATEUR')")
    public ResponseEntity<LigneFactureDto> createLigne(@RequestBody LigneFactureCreateDto createDto) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(ligneService.createLigne(createDto));
    }

    @PutMapping("/{id}")
    @PreAuthorize("hasAnyRole('ADMIN', 'FORMATEUR')")
    public ResponseEntity<LigneFactureDto> updateLigne(@PathVariable Long id,
                                                       @RequestBody LigneFactureCreateDto updateDto) {
        return ResponseEntity.ok(ligneService.updateLigne(id, updateDto));
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<Void> deleteLigne(@PathVariable Long id) {
        ligneService.deleteLigne(id);
        return ResponseEntity.noContent().build();
    }
}
