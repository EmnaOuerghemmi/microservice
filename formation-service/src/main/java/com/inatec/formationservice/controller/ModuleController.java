package com.inatec.formationservice.controller;

import com.inatec.formationservice.dto.ModuleCreateDto;
import com.inatec.formationservice.dto.ModuleDto;
import com.inatec.formationservice.service.ModuleService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/modules")
public class ModuleController {
    private final ModuleService moduleService;
    public ModuleController(ModuleService moduleService) { this.moduleService = moduleService; }
    @GetMapping
    public ResponseEntity<List<ModuleDto>> getAllModules() { return ResponseEntity.ok(moduleService.getAllModules()); }
    @GetMapping("/{id}")
    public ResponseEntity<ModuleDto> getModuleById(@PathVariable Long id) { return ResponseEntity.ok(moduleService.getModuleById(id)); }
    @GetMapping("/formation/{formationId}")
    public ResponseEntity<List<ModuleDto>> getModulesByFormation(@PathVariable Long formationId) { return ResponseEntity.ok(moduleService.getModulesByFormation(formationId)); }
    @PostMapping
    @PreAuthorize("hasAnyRole('ADMIN', 'FORMATEUR')")
    public ResponseEntity<ModuleDto> createModule(@RequestBody ModuleCreateDto createDto) { return ResponseEntity.status(HttpStatus.CREATED).body(moduleService.createModule(createDto)); }
    @PutMapping("/{id}")
    @PreAuthorize("hasAnyRole('ADMIN', 'FORMATEUR')")
    public ResponseEntity<ModuleDto> updateModule(@PathVariable Long id, @RequestBody ModuleCreateDto updateDto) { return ResponseEntity.ok(moduleService.updateModule(id, updateDto)); }
    @DeleteMapping("/{id}")
    @PreAuthorize("hasAnyRole('ADMIN', 'FORMATEUR')")
    public ResponseEntity<Void> deleteModule(@PathVariable Long id) { moduleService.deleteModule(id); return ResponseEntity.noContent().build(); }
}
