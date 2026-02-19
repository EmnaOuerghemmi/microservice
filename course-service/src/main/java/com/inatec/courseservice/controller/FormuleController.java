package com.inatec.courseservice.controller;

import com.inatec.courseservice.dto.FormuleCreateDto;
import com.inatec.courseservice.dto.FormuleDto;
import com.inatec.courseservice.service.FormuleService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/formules")
public class FormuleController {

    private final FormuleService formuleService;

    public FormuleController(FormuleService formuleService) {
        this.formuleService = formuleService;
    }

    @GetMapping
    public ResponseEntity<List<FormuleDto>> getAllFormules() {
        return ResponseEntity.ok(formuleService.getAllFormules());
    }

    @GetMapping("/{id}")
    public ResponseEntity<FormuleDto> getFormuleById(@PathVariable Long id) {
        return ResponseEntity.ok(formuleService.getFormuleById(id));
    }

    @GetMapping("/tableau/{tableauId}")
    public ResponseEntity<List<FormuleDto>> getFormulesByTableau(@PathVariable Long tableauId) {
        return ResponseEntity.ok(formuleService.getFormulesByTableau(tableauId));
    }

    @GetMapping("/cellule/{celluleCible}")
    public ResponseEntity<FormuleDto> getFormuleByCellule(@PathVariable String celluleCible) {
        return ResponseEntity.ok(formuleService.getFormuleByCellule(celluleCible));
    }

    @GetMapping("/tableau/{tableauId}/actives")
    public ResponseEntity<List<FormuleDto>> getFormulesActives(@PathVariable Long tableauId) {
        return ResponseEntity.ok(formuleService.getFormulesActives(tableauId));
    }

    @GetMapping("/{id}/valider")
    public ResponseEntity<Boolean> validerFormule(@PathVariable Long id) {
        return ResponseEntity.ok(formuleService.validerFormule(id));
    }

    @PostMapping
    @PreAuthorize("hasAnyRole('ADMIN', 'FORMATEUR')")
    public ResponseEntity<FormuleDto> createFormule(@RequestBody FormuleCreateDto createDto) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(formuleService.createFormule(createDto));
    }

    @PutMapping("/{id}")
    @PreAuthorize("hasAnyRole('ADMIN', 'FORMATEUR')")
    public ResponseEntity<FormuleDto> updateFormule(@PathVariable Long id,
                                                    @RequestBody FormuleCreateDto updateDto) {
        return ResponseEntity.ok(formuleService.updateFormule(id, updateDto));
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<Void> deleteFormule(@PathVariable Long id) {
        formuleService.deleteFormule(id);
        return ResponseEntity.noContent().build();
    }
}
