package com.inatec.courseservice.controller;

import com.inatec.courseservice.dto.ElementCoursCreateDto;
import com.inatec.courseservice.dto.ElementCoursDto;
import com.inatec.courseservice.service.ElementCoursService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/elements-cours")
public class ElementCoursController {

    private final ElementCoursService elementService;

    public ElementCoursController(ElementCoursService elementService) {
        this.elementService = elementService;
    }

    @GetMapping
    public ResponseEntity<List<ElementCoursDto>> getAllElements() {
        return ResponseEntity.ok(elementService.getAllElements());
    }

    @GetMapping("/{id}")
    public ResponseEntity<ElementCoursDto> getElementById(@PathVariable Long id) {
        return ResponseEntity.ok(elementService.getElementById(id));
    }

    @GetMapping("/module/{moduleId}")
    public ResponseEntity<List<ElementCoursDto>> getElementsByModule(@PathVariable Long moduleId) {
        return ResponseEntity.ok(elementService.getElementsByModule(moduleId));
    }

    @GetMapping("/module/{moduleId}/visibles")
    public ResponseEntity<List<ElementCoursDto>> getElementsVisibles(@PathVariable Long moduleId) {
        return ResponseEntity.ok(elementService.getElementsVisibles(moduleId));
    }

    @PostMapping("/{id}/dupliquer")
    @PreAuthorize("hasAnyRole('ADMIN', 'FORMATEUR')")
    public ResponseEntity<ElementCoursDto> dupliquerElement(@PathVariable Long id) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(elementService.dupliquerElement(id));
    }

    @PostMapping
    @PreAuthorize("hasAnyRole('ADMIN', 'FORMATEUR')")
    public ResponseEntity<ElementCoursDto> createElement(@RequestBody ElementCoursCreateDto createDto) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(elementService.createElement(createDto));
    }

    @PutMapping("/{id}")
    @PreAuthorize("hasAnyRole('ADMIN', 'FORMATEUR')")
    public ResponseEntity<ElementCoursDto> updateElement(@PathVariable Long id,
                                                         @RequestBody ElementCoursCreateDto updateDto) {
        return ResponseEntity.ok(elementService.updateElement(id, updateDto));
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<Void> deleteElement(@PathVariable Long id) {
        elementService.deleteElement(id);
        return ResponseEntity.noContent().build();
    }
}
