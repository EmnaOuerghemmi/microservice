package com.inatec.courseservice.controller;

import com.inatec.courseservice.dto.BlocFichierCreateDto;
import com.inatec.courseservice.dto.BlocFichierDto;
import com.inatec.courseservice.service.BlocFichierService;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/blocs-fichier")
public class BlocFichierController {

    private final BlocFichierService blocService;

    public BlocFichierController(BlocFichierService blocService) {
        this.blocService = blocService;
    }

    @GetMapping
    public ResponseEntity<List<BlocFichierDto>> getAllBlocs() {
        return ResponseEntity.ok(blocService.getAllBlocs());
    }

    @GetMapping("/{id}")
    public ResponseEntity<BlocFichierDto> getBlocById(@PathVariable Long id) {
        return ResponseEntity.ok(blocService.getBlocById(id));
    }

    @GetMapping("/element/{elementId}")
    public ResponseEntity<BlocFichierDto> getBlocByElement(@PathVariable Long elementId) {
        return ResponseEntity.ok(blocService.getBlocByElement(elementId));
    }

    @PostMapping
    @PreAuthorize("hasAnyRole('ADMIN', 'FORMATEUR')")
    public ResponseEntity<BlocFichierDto> createBloc(@RequestBody BlocFichierCreateDto createDto) {
        return ResponseEntity.ok(blocService.createBloc(createDto));
    }

    @PutMapping("/{id}")
    @PreAuthorize("hasAnyRole('ADMIN', 'FORMATEUR')")
    public ResponseEntity<BlocFichierDto> updateBloc(@PathVariable Long id,
                                                     @RequestBody BlocFichierCreateDto updateDto) {
        return ResponseEntity.ok(blocService.updateBloc(id, updateDto));
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasAnyRole('ADMIN', 'FORMATEUR')")
    public ResponseEntity<Void> deleteBloc(@PathVariable Long id) {
        blocService.deleteBloc(id);
        return ResponseEntity.noContent().build();
    }

    @PostMapping("/{id}/telecharger")
    public ResponseEntity<BlocFichierDto> incrementerTelechargement(@PathVariable Long id) {
        return ResponseEntity.ok(blocService.incrementerTelechargement(id));
    }
}
