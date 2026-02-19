package com.inatec.formateurservice.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import com.inatec.formateurservice.dto.SuiviApprenantCreateDto;
import com.inatec.formateurservice.dto.SuiviApprenantDto;
import com.inatec.formateurservice.service.SuiviApprenantService;

import java.util.List;

@RestController
@RequestMapping("/api/formateurs/suivi-apprenants")
public class SuiviApprenantController {

    private final SuiviApprenantService suiviService;

    public SuiviApprenantController(SuiviApprenantService suiviService) {
        this.suiviService = suiviService;
    }

    @GetMapping
    public ResponseEntity<List<SuiviApprenantDto>> getAllSuivis() {
        return ResponseEntity.ok(suiviService.getAllSuivis());
    }

    @GetMapping("/{id}")
    public ResponseEntity<SuiviApprenantDto> getSuiviById(@PathVariable Long id) {
        return ResponseEntity.ok(suiviService.getSuiviById(id));
    }

    @GetMapping("/formateur/{formateurId}")
    public ResponseEntity<List<SuiviApprenantDto>> getSuivisByFormateur(@PathVariable Long formateurId) {
        return ResponseEntity.ok(suiviService.getSuivisByFormateur(formateurId));
    }

    @GetMapping("/apprenant/{apprenantId}")
    public ResponseEntity<List<SuiviApprenantDto>> getSuivisByApprenant(@PathVariable Long apprenantId) {
        return ResponseEntity.ok(suiviService.getSuivisByApprenant(apprenantId));
    }

    @GetMapping("/statut/{statut}")
    public ResponseEntity<List<SuiviApprenantDto>> getSuivisByStatut(@PathVariable String statut) {
        return ResponseEntity.ok(suiviService.getSuivisByStatut(statut));
    }

    @GetMapping("/type/{typeEntretien}")
    public ResponseEntity<List<SuiviApprenantDto>> getSuivisByType(@PathVariable String typeEntretien) {
        return ResponseEntity.ok(suiviService.getSuivisByType(typeEntretien));
    }

    @GetMapping("/niveau/{niveauProgression}")
    public ResponseEntity<List<SuiviApprenantDto>> getSuivisByNiveau(@PathVariable String niveauProgression) {
        return ResponseEntity.ok(suiviService.getSuivisByNiveau(niveauProgression));
    }

    @PostMapping
    public ResponseEntity<SuiviApprenantDto> createSuivi(@RequestBody SuiviApprenantCreateDto createDto) {
        return ResponseEntity.ok(suiviService.createSuivi(createDto));
    }

    @PutMapping("/{id}")
    public ResponseEntity<SuiviApprenantDto> updateSuivi(@PathVariable Long id, @RequestBody SuiviApprenantCreateDto updateDto) {
        return ResponseEntity.ok(suiviService.updateSuivi(id, updateDto));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteSuivi(@PathVariable Long id) {
        suiviService.deleteSuivi(id);
        return ResponseEntity.noContent().build();
    }

    @PutMapping("/{id}/programmer-prochain")
    public ResponseEntity<SuiviApprenantDto> programmerProchainSuivi(@PathVariable Long id, @RequestParam int joursInterval) {
        return ResponseEntity.ok(suiviService.programmerProchainSuivi(id, joursInterval));
    }
}
