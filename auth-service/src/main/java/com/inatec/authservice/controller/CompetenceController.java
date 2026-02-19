package com.inatec.authservice.controller;

import com.inatec.authservice.dto.CompetenceCreateDto;
import com.inatec.authservice.dto.CompetenceDto;
import com.inatec.authservice.service.CompetenceService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/competences")
public class CompetenceController {
    private final CompetenceService competenceService;

    public CompetenceController(CompetenceService competenceService) {
        this.competenceService = competenceService;
    }

    @GetMapping
    public List<CompetenceDto> getAll() {
        return competenceService.getAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<CompetenceDto> getById(@PathVariable Long id) {
        return ResponseEntity.ok(competenceService.getById(id));
    }

    @PostMapping
    public ResponseEntity<CompetenceDto> create(@RequestBody CompetenceCreateDto dto) {
        return new ResponseEntity<>(competenceService.create(dto), HttpStatus.CREATED);
    }

    @PutMapping("/{id}")
    public ResponseEntity<CompetenceDto> update(@PathVariable Long id, @RequestBody CompetenceCreateDto dto) {
        return ResponseEntity.ok(competenceService.update(id, dto));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        competenceService.delete(id);
        return ResponseEntity.noContent().build();
    }
}
