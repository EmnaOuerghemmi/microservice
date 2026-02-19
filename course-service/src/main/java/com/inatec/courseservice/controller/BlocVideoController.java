package com.inatec.courseservice.controller;

import com.inatec.courseservice.dto.BlocVideoCreateDto;
import com.inatec.courseservice.dto.BlocVideoDto;
import com.inatec.courseservice.service.BlocVideoService;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/blocs-video")
public class BlocVideoController {

    private final BlocVideoService blocService;

    public BlocVideoController(BlocVideoService blocService) {
        this.blocService = blocService;
    }

    @GetMapping
    public ResponseEntity<List<BlocVideoDto>> getAllBlocs() {
        return ResponseEntity.ok(blocService.getAllBlocs());
    }

    @GetMapping("/{id}")
    public ResponseEntity<BlocVideoDto> getBlocById(@PathVariable Long id) {
        return ResponseEntity.ok(blocService.getBlocById(id));
    }

    @GetMapping("/element/{elementId}")
    public ResponseEntity<BlocVideoDto> getBlocByElement(@PathVariable Long elementId) {
        return ResponseEntity.ok(blocService.getBlocByElement(elementId));
    }

    @PostMapping
    @PreAuthorize("hasAnyRole('ADMIN', 'FORMATEUR')")
    public ResponseEntity<BlocVideoDto> createBloc(@RequestBody BlocVideoCreateDto createDto) {
        return ResponseEntity.ok(blocService.createBloc(createDto));
    }

    @PutMapping("/{id}")
    @PreAuthorize("hasAnyRole('ADMIN', 'FORMATEUR')")
    public ResponseEntity<BlocVideoDto> updateBloc(@PathVariable Long id,
                                                   @RequestBody BlocVideoCreateDto updateDto) {
        return ResponseEntity.ok(blocService.updateBloc(id, updateDto));
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasAnyRole('ADMIN', 'FORMATEUR')")
    public ResponseEntity<Void> deleteBloc(@PathVariable Long id) {
        blocService.deleteBloc(id);
        return ResponseEntity.noContent().build();
    }
}
