package com.inatec.courseservice.controller;

import com.inatec.courseservice.dto.TableauInteractifCreateDto;
import com.inatec.courseservice.dto.TableauInteractifDto;
import com.inatec.courseservice.service.TableauInteractifService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/tableaux-interactifs")
public class TableauInteractifController {

    private final TableauInteractifService tableauService;

    public TableauInteractifController(TableauInteractifService tableauService) {
        this.tableauService = tableauService;
    }

    @GetMapping
    public ResponseEntity<List<TableauInteractifDto>> getAllTableaux() {
        return ResponseEntity.ok(tableauService.getAllTableaux());
    }

    @GetMapping("/{id}")
    public ResponseEntity<TableauInteractifDto> getTableauById(@PathVariable Long id) {
        return ResponseEntity.ok(tableauService.getTableauById(id));
    }

    @GetMapping("/cours/{coursId}")
    public ResponseEntity<List<TableauInteractifDto>> getTableauxByCours(@PathVariable Long coursId) {
        return ResponseEntity.ok(tableauService.getTableauxByCours(coursId));
    }

    @GetMapping("/partages")
    public ResponseEntity<List<TableauInteractifDto>> getTableauxPartages() {
        return ResponseEntity.ok(tableauService.getTableauxPartages());
    }

    @PostMapping
    @PreAuthorize("hasAnyRole('ADMIN', 'FORMATEUR')")
    public ResponseEntity<TableauInteractifDto> createTableau(@RequestBody TableauInteractifCreateDto createDto) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(tableauService.createTableau(createDto));
    }

    @PutMapping("/{id}")
    @PreAuthorize("hasAnyRole('ADMIN', 'FORMATEUR')")
    public ResponseEntity<TableauInteractifDto> updateTableau(@PathVariable Long id,
                                                              @RequestBody TableauInteractifCreateDto updateDto) {
        return ResponseEntity.ok(tableauService.updateTableau(id, updateDto));
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<Void> deleteTableau(@PathVariable Long id) {
        tableauService.deleteTableau(id);
        return ResponseEntity.noContent().build();
    }
}
