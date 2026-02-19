package com.inatec.formateurservice.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import com.inatec.formateurservice.dto.CalendrierFormateurCreateDto;
import com.inatec.formateurservice.dto.CalendrierFormateurDto;
import com.inatec.formateurservice.service.CalendrierFormateurService;

import java.util.List;

@RestController
@RequestMapping("/api/formateurs/calendriers")
public class CalendrierFormateurController {

    private final CalendrierFormateurService calendrierService;

    public CalendrierFormateurController(CalendrierFormateurService calendrierService) {
        this.calendrierService = calendrierService;
    }

    @GetMapping
    public ResponseEntity<List<CalendrierFormateurDto>> getAllCalendriers() {
        return ResponseEntity.ok(calendrierService.getAllCalendriers());
    }

    @GetMapping("/{id}")
    public ResponseEntity<CalendrierFormateurDto> getCalendrierById(@PathVariable Long id) {
        return ResponseEntity.ok(calendrierService.getCalendrierById(id));
    }

    @GetMapping("/formateur/{formateurId}")
    public ResponseEntity<List<CalendrierFormateurDto>> getCalendriersByFormateur(@PathVariable Long formateurId) {
        return ResponseEntity.ok(calendrierService.getCalendriersByFormateur(formateurId));
    }

    @GetMapping("/type/{type}")
    public ResponseEntity<List<CalendrierFormateurDto>> getCalendriersByType(@PathVariable String type) {
        return ResponseEntity.ok(calendrierService.getCalendriersByType(type));
    }

    @GetMapping("/partages")
    public ResponseEntity<List<CalendrierFormateurDto>> getCalendriersPartages() {
        return ResponseEntity.ok(calendrierService.getCalendriersPartages());
    }

    @PostMapping
    public ResponseEntity<CalendrierFormateurDto> createCalendrier(@RequestBody CalendrierFormateurCreateDto createDto) {
        return ResponseEntity.ok(calendrierService.createCalendrier(createDto));
    }

    @PutMapping("/{id}")
    public ResponseEntity<CalendrierFormateurDto> updateCalendrier(@PathVariable Long id, @RequestBody CalendrierFormateurCreateDto updateDto) {
        return ResponseEntity.ok(calendrierService.updateCalendrier(id, updateDto));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteCalendrier(@PathVariable Long id) {
        calendrierService.deleteCalendrier(id);
        return ResponseEntity.noContent().build();
    }
}
