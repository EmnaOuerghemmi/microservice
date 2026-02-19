package com.inatec.formationservice.controller;

import com.inatec.formationservice.dto.RessourceCreateDto;
import com.inatec.formationservice.dto.RessourceDto;
import com.inatec.formationservice.service.RessourceService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/ressources")
public class RessourceController {
    private final RessourceService ressourceService;
    public RessourceController(RessourceService ressourceService) { this.ressourceService = ressourceService; }
    @GetMapping
    public ResponseEntity<List<RessourceDto>> getAllRessources() { return ResponseEntity.ok(ressourceService.getAllRessources()); }
    @GetMapping("/{id}")
    public ResponseEntity<RessourceDto> getRessourceById(@PathVariable Long id) { return ResponseEntity.ok(ressourceService.getRessourceById(id)); }
    @GetMapping("/module/{moduleId}")
    public ResponseEntity<List<RessourceDto>> getRessourcesByModule(@PathVariable Long moduleId) { return ResponseEntity.ok(ressourceService.getRessourcesByModule(moduleId)); }
    @GetMapping("/auteur/{auteurId}")
    @PreAuthorize("hasAnyRole('ADMIN', 'FORMATEUR')")
    public ResponseEntity<List<RessourceDto>> getRessourcesByAuteur(@PathVariable Long auteurId) { return ResponseEntity.ok(ressourceService.getRessourcesByAuteur(auteurId)); }
    @GetMapping("/type/{type}")
    public ResponseEntity<List<RessourceDto>> getRessourcesByType(@PathVariable String type) { return ResponseEntity.ok(ressourceService.getRessourcesByType(type)); }
    @PostMapping
    @PreAuthorize("hasAnyRole('ADMIN', 'FORMATEUR')")
    public ResponseEntity<RessourceDto> createRessource(@RequestBody RessourceCreateDto createDto) { return ResponseEntity.status(HttpStatus.CREATED).body(ressourceService.createRessource(createDto)); }
    @PutMapping("/{id}")
    @PreAuthorize("hasAnyRole('ADMIN', 'FORMATEUR')")
    public ResponseEntity<RessourceDto> updateRessource(@PathVariable Long id, @RequestBody RessourceCreateDto updateDto) { return ResponseEntity.ok(ressourceService.updateRessource(id, updateDto)); }
    @DeleteMapping("/{id}")
    @PreAuthorize("hasAnyRole('ADMIN', 'FORMATEUR')")
    public ResponseEntity<Void> deleteRessource(@PathVariable Long id) { ressourceService.deleteRessource(id); return ResponseEntity.noContent().build(); }
}
