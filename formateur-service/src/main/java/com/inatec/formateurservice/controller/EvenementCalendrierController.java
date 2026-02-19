package com.inatec.formateurservice.controller;

import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import com.inatec.formateurservice.dto.EvenementCalendrierCreateDto;
import com.inatec.formateurservice.dto.EvenementCalendrierDto;
import com.inatec.formateurservice.service.EvenementCalendrierService;

import java.time.LocalDateTime;
import java.util.List;

@RestController
@RequestMapping("/api/formateurs/evenements")
public class EvenementCalendrierController {

    private final EvenementCalendrierService evenementService;

    public EvenementCalendrierController(EvenementCalendrierService evenementService) {
        this.evenementService = evenementService;
    }

    @GetMapping
    public ResponseEntity<List<EvenementCalendrierDto>> getAllEvenements() {
        return ResponseEntity.ok(evenementService.getAllEvenements());
    }

    @GetMapping("/{id}")
    public ResponseEntity<EvenementCalendrierDto> getEvenementById(@PathVariable Long id) {
        return ResponseEntity.ok(evenementService.getEvenementById(id));
    }

    @GetMapping("/calendrier/{calendrierId}")
    public ResponseEntity<List<EvenementCalendrierDto>> getEvenementsByCalendrier(@PathVariable Long calendrierId) {
        return ResponseEntity.ok(evenementService.getEvenementsByCalendrier(calendrierId));
    }

    @GetMapping("/type/{type}")
    public ResponseEntity<List<EvenementCalendrierDto>> getEvenementsByType(@PathVariable String type) {
        return ResponseEntity.ok(evenementService.getEvenementsByType(type));
    }

    @GetMapping("/statut/{statut}")
    public ResponseEntity<List<EvenementCalendrierDto>> getEvenementsByStatut(@PathVariable String statut) {
        return ResponseEntity.ok(evenementService.getEvenementsByStatut(statut));
    }

    @GetMapping("/periode")
    public ResponseEntity<List<EvenementCalendrierDto>> getEvenementsByPeriode(
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime debut,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime fin) {
        return ResponseEntity.ok(evenementService.getEvenementsByPeriode(debut, fin));
    }

    @PostMapping
    public ResponseEntity<EvenementCalendrierDto> createEvenement(@RequestBody EvenementCalendrierCreateDto createDto) {
        return ResponseEntity.ok(evenementService.createEvenement(createDto));
    }

    @PutMapping("/{id}")
    public ResponseEntity<EvenementCalendrierDto> updateEvenement(@PathVariable Long id, @RequestBody EvenementCalendrierCreateDto updateDto) {
        return ResponseEntity.ok(evenementService.updateEvenement(id, updateDto));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteEvenement(@PathVariable Long id) {
        evenementService.deleteEvenement(id);
        return ResponseEntity.noContent().build();
    }
}
