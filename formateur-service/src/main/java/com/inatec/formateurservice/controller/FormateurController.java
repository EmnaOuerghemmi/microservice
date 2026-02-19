package com.inatec.formateurservice.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import com.inatec.formateurservice.dto.FormateurCreateDto;
import com.inatec.formateurservice.dto.FormateurDto;
import com.inatec.formateurservice.service.FormateurService;

import java.util.List;

@RestController
@RequestMapping("/api/formateurs")
public class FormateurController {

    private final FormateurService formateurService;

    public FormateurController(FormateurService formateurService) {
        this.formateurService = formateurService;
    }

    @GetMapping
    public ResponseEntity<List<FormateurDto>> getAllFormateurs() {
        return ResponseEntity.ok(formateurService.getAllFormateurs());
    }

    @GetMapping("/{id}")
    public ResponseEntity<FormateurDto> getFormateurById(@PathVariable Long id) {
        return ResponseEntity.ok(formateurService.getFormateurById(id));
    }

    @GetMapping("/utilisateur/{utilisateurId}")
    public ResponseEntity<FormateurDto> getFormateurByUtilisateurId(@PathVariable Long utilisateurId) {
        return ResponseEntity.ok(formateurService.getFormateurByUtilisateurId(utilisateurId));
    }

    @GetMapping("/specialite/{specialite}")
    public ResponseEntity<List<FormateurDto>> getFormateursBySpecialite(@PathVariable String specialite) {
        return ResponseEntity.ok(formateurService.getFormateursBySpecialite(specialite));
    }

    @GetMapping("/expertise/{niveauExpertise}")
    public ResponseEntity<List<FormateurDto>> getFormateursByNiveauExpertise(@PathVariable String niveauExpertise) {
        return ResponseEntity.ok(formateurService.getFormateursByNiveauExpertise(niveauExpertise));
    }

    @GetMapping("/statut/{statut}")
    public ResponseEntity<List<FormateurDto>> getFormateursByStatut(@PathVariable String statut) {
        return ResponseEntity.ok(formateurService.getFormateursByStatut(statut));
    }

    @PostMapping
    public ResponseEntity<FormateurDto> createFormateur(@RequestBody FormateurCreateDto createDto) {
        return ResponseEntity.ok(formateurService.createFormateur(createDto));
    }

    @PutMapping("/{id}")
    public ResponseEntity<FormateurDto> updateFormateur(@PathVariable Long id, @RequestBody FormateurCreateDto updateDto) {
        return ResponseEntity.ok(formateurService.updateFormateur(id, updateDto));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteFormateur(@PathVariable Long id) {
        formateurService.deleteFormateur(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/{id}/cout-session")
    public ResponseEntity<Float> calculerCoutSession(@PathVariable Long id, @RequestParam Integer heures) {
        return ResponseEntity.ok(formateurService.calculerCoutSession(id, heures));
    }
}
