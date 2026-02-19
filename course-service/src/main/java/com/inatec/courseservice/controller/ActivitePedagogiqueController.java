package com.inatec.courseservice.controller;

import com.inatec.courseservice.dto.ActivitePedagogiqueCreateDto;
import com.inatec.courseservice.dto.ActivitePedagogiqueDto;
import com.inatec.courseservice.service.ActivitePedagogiqueService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/activites-pedagogiques")
public class ActivitePedagogiqueController {

    private final ActivitePedagogiqueService activiteService;

    public ActivitePedagogiqueController(ActivitePedagogiqueService activiteService) {
        this.activiteService = activiteService;
    }

    @GetMapping
    public ResponseEntity<List<ActivitePedagogiqueDto>> getAllActivites() {
        return ResponseEntity.ok(activiteService.getAllActivites());
    }

    @GetMapping("/{id}")
    public ResponseEntity<ActivitePedagogiqueDto> getActiviteById(@PathVariable Long id) {
        return ResponseEntity.ok(activiteService.getActiviteById(id));
    }

    @GetMapping("/module/{moduleId}")
    public ResponseEntity<List<ActivitePedagogiqueDto>> getActivitesByModule(@PathVariable Long moduleId) {
        return ResponseEntity.ok(activiteService.getActivitesByModule(moduleId));
    }

    @GetMapping("/type/{type}")
    public ResponseEntity<List<ActivitePedagogiqueDto>> getActivitesByType(@PathVariable String type) {
        return ResponseEntity.ok(activiteService.getActivitesByType(type));
    }

    @GetMapping("/difficulte/{difficulte}")
    public ResponseEntity<List<ActivitePedagogiqueDto>> getActivitesByDifficulte(@PathVariable String difficulte) {
        return ResponseEntity.ok(activiteService.getActivitesByDifficulte(difficulte));
    }

    @PostMapping
    @PreAuthorize("hasAnyRole('ADMIN', 'FORMATEUR')")
    public ResponseEntity<ActivitePedagogiqueDto> createActivite(@RequestBody ActivitePedagogiqueCreateDto createDto) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(activiteService.createActivite(createDto));
    }

    @PutMapping("/{id}")
    @PreAuthorize("hasAnyRole('ADMIN', 'FORMATEUR')")
    public ResponseEntity<ActivitePedagogiqueDto> updateActivite(@PathVariable Long id,
                                                                 @RequestBody ActivitePedagogiqueCreateDto updateDto) {
        return ResponseEntity.ok(activiteService.updateActivite(id, updateDto));
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasAnyRole('ADMIN', 'FORMATEUR')")
    public ResponseEntity<Void> deleteActivite(@PathVariable Long id) {
        activiteService.deleteActivite(id);
        return ResponseEntity.noContent().build();
    }
}
