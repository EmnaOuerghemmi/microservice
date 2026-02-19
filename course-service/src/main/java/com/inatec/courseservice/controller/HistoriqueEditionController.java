package com.inatec.courseservice.controller;

import com.inatec.courseservice.dto.HistoriqueEditionCreateDto;
import com.inatec.courseservice.dto.HistoriqueEditionDto;
import com.inatec.courseservice.service.HistoriqueEditionService;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/historique-edition")
public class HistoriqueEditionController {

    private final HistoriqueEditionService historiqueService;

    public HistoriqueEditionController(HistoriqueEditionService historiqueService) {
        this.historiqueService = historiqueService;
    }

    @GetMapping
    public ResponseEntity<List<HistoriqueEditionDto>> getAllHistoriques() {
        return ResponseEntity.ok(historiqueService.getAllHistoriques());
    }

    @GetMapping("/{id}")
    public ResponseEntity<HistoriqueEditionDto> getHistoriqueById(@PathVariable Long id) {
        return ResponseEntity.ok(historiqueService.getHistoriqueById(id));
    }

    @GetMapping("/cours/{coursId}")
    public ResponseEntity<List<HistoriqueEditionDto>> getHistoriquesByCours(@PathVariable Long coursId) {
        return ResponseEntity.ok(historiqueService.getHistoriquesByCours(coursId));
    }

    @GetMapping("/utilisateur/{utilisateurId}")
    public ResponseEntity<List<HistoriqueEditionDto>> getHistoriquesByUtilisateur(@PathVariable Long utilisateurId) {
        return ResponseEntity.ok(historiqueService.getHistoriquesByUtilisateur(utilisateurId));
    }

    @GetMapping("/recents")
    public ResponseEntity<List<HistoriqueEditionDto>> getHistoriquesRecents() {
        return ResponseEntity.ok(historiqueService.getHistoriquesRecents());
    }

    @PostMapping
    @PreAuthorize("hasAnyRole('ADMIN', 'FORMATEUR')")
    public ResponseEntity<HistoriqueEditionDto> createHistorique(@RequestBody HistoriqueEditionCreateDto createDto) {
        return ResponseEntity.ok(historiqueService.createHistorique(createDto));
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<Void> deleteHistorique(@PathVariable Long id) {
        historiqueService.deleteHistorique(id);
        return ResponseEntity.noContent().build();
    }
}
