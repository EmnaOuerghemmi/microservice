package com.inatec.courseservice.controller;

import com.inatec.courseservice.dto.ModuleCoursCreateDto;
import com.inatec.courseservice.dto.ModuleCoursDto;
import com.inatec.courseservice.service.ModuleCoursService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/modules-cours")
public class ModuleCoursController {

    private final ModuleCoursService moduleService;

    public ModuleCoursController(ModuleCoursService moduleService) {
        this.moduleService = moduleService;
    }

    @GetMapping
    public ResponseEntity<List<ModuleCoursDto>> getAllModules() {
        return ResponseEntity.ok(moduleService.getAllModules());
    }

    @GetMapping("/{id}")
    public ResponseEntity<ModuleCoursDto> getModuleById(@PathVariable Long id) {
        return ResponseEntity.ok(moduleService.getModuleById(id));
    }

    @GetMapping("/cours/{coursId}")
    public ResponseEntity<List<ModuleCoursDto>> getModulesByCours(@PathVariable Long coursId) {
        return ResponseEntity.ok(moduleService.getModulesByCours(coursId));
    }

    @PostMapping
    @PreAuthorize("hasAnyRole('ADMIN', 'FORMATEUR')")
    public ResponseEntity<ModuleCoursDto> createModule(@RequestBody ModuleCoursCreateDto createDto) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(moduleService.createModule(createDto));
    }

    @PutMapping("/{id}")
    @PreAuthorize("hasAnyRole('ADMIN', 'FORMATEUR')")
    public ResponseEntity<ModuleCoursDto> updateModule(@PathVariable Long id,
                                                       @RequestBody ModuleCoursCreateDto updateDto) {
        return ResponseEntity.ok(moduleService.updateModule(id, updateDto));
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasAnyRole('ADMIN', 'FORMATEUR')")
    public ResponseEntity<Void> deleteModule(@PathVariable Long id) {
        moduleService.deleteModule(id);
        return ResponseEntity.noContent().build();
    }

    @PostMapping("/cours/{coursId}/reorganiser")
    @PreAuthorize("hasAnyRole('ADMIN', 'FORMATEUR')")
    public ResponseEntity<Void> reorganiserModules(@PathVariable Long coursId,
                                                   @RequestBody List<Long> nouvelOrdre) {
        moduleService.reorganiserModules(coursId, nouvelOrdre);
        return ResponseEntity.ok().build();
    }
}
