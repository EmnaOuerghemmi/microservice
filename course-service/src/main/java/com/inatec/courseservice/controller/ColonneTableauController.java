package com.inatec.courseservice.controller;

import com.inatec.courseservice.dto.ColonneTableauCreateDto;
import com.inatec.courseservice.dto.ColonneTableauDto;
import com.inatec.courseservice.service.ColonneTableauService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/colonnes-tableau")
public class ColonneTableauController {

    private final ColonneTableauService colonneService;

    public ColonneTableauController(ColonneTableauService colonneService) {
        this.colonneService = colonneService;
    }

    @GetMapping
    public ResponseEntity<List<ColonneTableauDto>> getAllColonnes() {
        return ResponseEntity.ok(colonneService.getAllColonnes());
    }

    @GetMapping("/{id}")
    public ResponseEntity<ColonneTableauDto> getColonneById(@PathVariable Long id) {
        return ResponseEntity.ok(colonneService.getColonneById(id));
    }

    @GetMapping("/tableau/{tableauId}")
    public ResponseEntity<List<ColonneTableauDto>> getColonnesByTableau(@PathVariable Long tableauId) {
        return ResponseEntity.ok(colonneService.getColonnesByTableau(tableauId));
    }

    @GetMapping("/type/{type}")
    public ResponseEntity<List<ColonneTableauDto>> getColonnesByType(@PathVariable String type) {
        return ResponseEntity.ok(colonneService.getColonnesByType(type));
    }

    @GetMapping("/{id}/valider")
    public ResponseEntity<Boolean> validerValeur(@PathVariable Long id, @RequestParam String valeur) {
        return ResponseEntity.ok(colonneService.validerValeurColonne(id, valeur));
    }

    @PostMapping
    @PreAuthorize("hasAnyRole('ADMIN', 'FORMATEUR')")
    public ResponseEntity<ColonneTableauDto> createColonne(@RequestBody ColonneTableauCreateDto createDto) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(colonneService.createColonne(createDto));
    }

    @PutMapping("/{id}")
    @PreAuthorize("hasAnyRole('ADMIN', 'FORMATEUR')")
    public ResponseEntity<ColonneTableauDto> updateColonne(@PathVariable Long id,
                                                           @RequestBody ColonneTableauCreateDto updateDto) {
        return ResponseEntity.ok(colonneService.updateColonne(id, updateDto));
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<Void> deleteColonne(@PathVariable Long id) {
        colonneService.deleteColonne(id);
        return ResponseEntity.noContent().build();
    }
}
