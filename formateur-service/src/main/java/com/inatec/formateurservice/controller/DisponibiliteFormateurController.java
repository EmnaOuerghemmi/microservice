package com.inatec.formateurservice.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import com.inatec.formateurservice.dto.DisponibiliteFormateurCreateDto;
import com.inatec.formateurservice.dto.DisponibiliteFormateurDto;
import com.inatec.formateurservice.service.DisponibiliteFormateurService;

import java.time.LocalTime;
import java.util.List;

@RestController
@RequestMapping("/api/formateurs/disponibilites")
public class DisponibiliteFormateurController {

    private final DisponibiliteFormateurService disponibiliteService;

    public DisponibiliteFormateurController(DisponibiliteFormateurService disponibiliteService) {
        this.disponibiliteService = disponibiliteService;
    }

    @GetMapping
    public ResponseEntity<List<DisponibiliteFormateurDto>> getAllDisponibilites() {
        return ResponseEntity.ok(disponibiliteService.getAllDisponibilites());
    }

    @GetMapping("/{id}")
    public ResponseEntity<DisponibiliteFormateurDto> getDisponibiliteById(@PathVariable Long id) {
        return ResponseEntity.ok(disponibiliteService.getDisponibiliteById(id));
    }

    @GetMapping("/formateur/{formateurId}")
    public ResponseEntity<List<DisponibiliteFormateurDto>> getDisponibilitesByFormateur(@PathVariable Long formateurId) {
        return ResponseEntity.ok(disponibiliteService.getDisponibilitesByFormateur(formateurId));
    }

    @GetMapping("/jour/{jourSemaine}")
    public ResponseEntity<List<DisponibiliteFormateurDto>> getDisponibilitesByJour(@PathVariable String jourSemaine) {
        return ResponseEntity.ok(disponibiliteService.getDisponibilitesByJour(jourSemaine));
    }

    @PostMapping
    public ResponseEntity<DisponibiliteFormateurDto> createDisponibilite(@RequestBody DisponibiliteFormateurCreateDto createDto) {
        return ResponseEntity.ok(disponibiliteService.createDisponibilite(createDto));
    }

    @PutMapping("/{id}")
    public ResponseEntity<DisponibiliteFormateurDto> updateDisponibilite(@PathVariable Long id, @RequestBody DisponibiliteFormateurCreateDto updateDto) {
        return ResponseEntity.ok(disponibiliteService.updateDisponibilite(id, updateDto));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteDisponibilite(@PathVariable Long id) {
        disponibiliteService.deleteDisponibilite(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/verifier")
    public ResponseEntity<Boolean> verifierDisponibilite(@RequestParam Long formateurId,
                                                         @RequestParam String jourSemaine,
                                                         @RequestParam String heure) {
        return ResponseEntity.ok(disponibiliteService.verifierDisponibilite(formateurId, jourSemaine, LocalTime.parse(heure)));
    }
}
