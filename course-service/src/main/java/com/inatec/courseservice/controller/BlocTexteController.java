package com.inatec.courseservice.controller;

import com.inatec.courseservice.dto.BlocTexteCreateDto;
import com.inatec.courseservice.dto.BlocTexteDto;
import com.inatec.courseservice.service.BlocTexteService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/blocs-texte")
public class BlocTexteController {

    private final BlocTexteService blocService;

    public BlocTexteController(BlocTexteService blocService) {
        this.blocService = blocService;
    }

    @GetMapping
    public ResponseEntity<List<BlocTexteDto>> getAllBlocs() {
        return ResponseEntity.ok(blocService.getAllBlocs());
    }

    @GetMapping("/{id}")
    public ResponseEntity<BlocTexteDto> getBlocById(@PathVariable Long id) {
        return ResponseEntity.ok(blocService.getBlocById(id));
    }

    @GetMapping("/element/{elementId}")
    public ResponseEntity<BlocTexteDto> getBlocByElement(@PathVariable Long elementId) {
        return ResponseEntity.ok(blocService.getBlocByElement(elementId));
    }

    @PostMapping
    @PreAuthorize("hasAnyRole('ADMIN', 'FORMATEUR')")
    public ResponseEntity<BlocTexteDto> createBloc(@RequestBody BlocTexteCreateDto createDto) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(blocService.createBloc(createDto));
    }

    @PutMapping("/{id}")
    @PreAuthorize("hasAnyRole('ADMIN', 'FORMATEUR')")
    public ResponseEntity<BlocTexteDto> updateBloc(@PathVariable Long id,
                                                   @RequestBody BlocTexteCreateDto updateDto) {
        return ResponseEntity.ok(blocService.updateBloc(id, updateDto));
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<Void> deleteBloc(@PathVariable Long id) {
        blocService.deleteBloc(id);
        return ResponseEntity.noContent().build();
    }
}
