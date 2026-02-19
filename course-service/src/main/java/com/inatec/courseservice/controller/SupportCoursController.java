package com.inatec.courseservice.controller;

import com.inatec.courseservice.dto.SupportCoursCreateDto;
import com.inatec.courseservice.dto.SupportCoursDto;
import com.inatec.courseservice.service.SupportCoursService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/supports-cours")
public class SupportCoursController {

    private final SupportCoursService supportService;

    public SupportCoursController(SupportCoursService supportService) {
        this.supportService = supportService;
    }

    @GetMapping
    public ResponseEntity<List<SupportCoursDto>> getAllSupports() {
        return ResponseEntity.ok(supportService.getAllSupports());
    }

    @GetMapping("/{id}")
    public ResponseEntity<SupportCoursDto> getSupportById(@PathVariable Long id) {
        return ResponseEntity.ok(supportService.getSupportById(id));
    }

    @GetMapping("/cours/{coursId}")
    public ResponseEntity<List<SupportCoursDto>> getSupportsByCours(@PathVariable Long coursId) {
        return ResponseEntity.ok(supportService.getSupportsByCours(coursId));
    }

    @GetMapping("/type/{typeSupport}")
    public ResponseEntity<List<SupportCoursDto>> getSupportsByType(@PathVariable String typeSupport) {
        return ResponseEntity.ok(supportService.getSupportsByType(typeSupport));
    }

    @GetMapping("/interactifs")
    public ResponseEntity<List<SupportCoursDto>> getSupportsInteractifs() {
        return ResponseEntity.ok(supportService.getSupportsInteractifs());
    }

    @PostMapping
    @PreAuthorize("hasAnyRole('ADMIN', 'FORMATEUR')")
    public ResponseEntity<SupportCoursDto> createSupport(@RequestBody SupportCoursCreateDto createDto) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(supportService.createSupport(createDto));
    }

    @PutMapping("/{id}")
    @PreAuthorize("hasAnyRole('ADMIN', 'FORMATEUR')")
    public ResponseEntity<SupportCoursDto> updateSupport(@PathVariable Long id,
                                                         @RequestBody SupportCoursCreateDto updateDto) {
        return ResponseEntity.ok(supportService.updateSupport(id, updateDto));
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<Void> deleteSupport(@PathVariable Long id) {
        supportService.deleteSupport(id);
        return ResponseEntity.noContent().build();
    }
}
