package com.inatec.courseservice.controller;

import com.inatec.courseservice.dto.BlocListeCreateDto;
import com.inatec.courseservice.dto.BlocListeDto;
import com.inatec.courseservice.service.BlocListeService;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/blocs-liste")
public class BlocListeController {

    private final BlocListeService blocService;

    public BlocListeController(BlocListeService blocService) {
        this.blocService = blocService;
    }

    @GetMapping
    public ResponseEntity<List<BlocListeDto>> getAllBlocs() {
        return ResponseEntity.ok(blocService.getAllBlocs());
    }

    @GetMapping("/{id}")
    public ResponseEntity<BlocListeDto> getBlocById(@PathVariable Long id) {
        return ResponseEntity.ok(blocService.getBlocById(id));
    }

    @GetMapping("/element/{elementId}")
    public ResponseEntity<BlocListeDto> getBlocByElement(@PathVariable Long elementId) {
        return ResponseEntity.ok(blocService.getBlocByElement(elementId));
    }

    @GetMapping("/type/{type}")
    public ResponseEntity<List<BlocListeDto>> getBlocsByType(@PathVariable String type) {
        return ResponseEntity.ok(blocService.getBlocsByType(type));
    }

    @PostMapping
    @PreAuthorize("hasAnyRole('ADMIN', 'FORMATEUR')")
    public ResponseEntity<BlocListeDto> createBloc(@RequestBody BlocListeCreateDto createDto) {
        return ResponseEntity.ok(blocService.createBloc(createDto));
    }

    @PutMapping("/{id}")
    @PreAuthorize("hasAnyRole('ADMIN', 'FORMATEUR')")
    public ResponseEntity<BlocListeDto> updateBloc(@PathVariable Long id,
                                                   @RequestBody BlocListeCreateDto updateDto) {
        return ResponseEntity.ok(blocService.updateBloc(id, updateDto));
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasAnyRole('ADMIN', 'FORMATEUR')")
    public ResponseEntity<Void> deleteBloc(@PathVariable Long id) {
        blocService.deleteBloc(id);
        return ResponseEntity.noContent().build();
    }
}
