package com.inatec.billingservice.controller;

import com.inatec.billingservice.dto.FactureFormateurCreateDto;
import com.inatec.billingservice.dto.FactureFormateurDto;
import com.inatec.billingservice.service.FactureFormateurService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/factures-formateur")
public class FactureFormateurController {

    private final FactureFormateurService factureService;

    public FactureFormateurController(FactureFormateurService factureService) {
        this.factureService = factureService;
    }

    @GetMapping
    public ResponseEntity<List<FactureFormateurDto>> getAllFactures() {
        return ResponseEntity.ok(factureService.getAllFactures());
    }

    @GetMapping("/{id}")
    public ResponseEntity<FactureFormateurDto> getFactureById(@PathVariable Long id) {
        return ResponseEntity.ok(factureService.getFactureById(id));
    }

    @GetMapping("/formateur/{formateurId}")
    public ResponseEntity<List<FactureFormateurDto>> getFacturesByFormateur(@PathVariable Long formateurId) {
        return ResponseEntity.ok(factureService.getFacturesByFormateur(formateurId));
    }

    @GetMapping("/statut/{statut}")
    public ResponseEntity<List<FactureFormateurDto>> getFacturesByStatut(@PathVariable String statut) {
        return ResponseEntity.ok(factureService.getFacturesByStatut(statut));
    }

    @GetMapping("/numero/{numeroFacture}")
    public ResponseEntity<FactureFormateurDto> getFactureByNumero(@PathVariable String numeroFacture) {
        return ResponseEntity.ok(factureService.getFactureByNumero(numeroFacture));
    }

    @PostMapping
    @PreAuthorize("hasAnyRole('ADMIN', 'FORMATEUR')")
    public ResponseEntity<FactureFormateurDto> createFacture(@RequestBody FactureFormateurCreateDto createDto) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(factureService.createFacture(createDto));
    }

    @PutMapping("/{id}")
    @PreAuthorize("hasAnyRole('ADMIN', 'FORMATEUR')")
    public ResponseEntity<FactureFormateurDto> updateFacture(@PathVariable Long id,
                                                             @RequestBody FactureFormateurCreateDto updateDto) {
        return ResponseEntity.ok(factureService.updateFacture(id, updateDto));
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<Void> deleteFacture(@PathVariable Long id) {
        factureService.deleteFacture(id);
        return ResponseEntity.noContent().build();
    }

    @PutMapping("/{id}/calculer-total")
    @PreAuthorize("hasAnyRole('ADMIN', 'FORMATEUR')")
    public ResponseEntity<FactureFormateurDto> calculerTotal(@PathVariable Long id) {
        return ResponseEntity.ok(factureService.calculerTotalFacture(id));
    }

    @PutMapping("/{id}/statut/{nouveauStatut}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<FactureFormateurDto> changerStatut(@PathVariable Long id,
                                                             @PathVariable String nouveauStatut) {
        return ResponseEntity.ok(factureService.changerStatut(id, nouveauStatut));
    }
}
