package com.inatec.courseservice.controller;

import com.inatec.courseservice.dto.BlocCodeCreateDto;
import com.inatec.courseservice.dto.BlocCodeDto;
import com.inatec.courseservice.service.BlocCodeService;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/blocs-code")
public class BlocCodeController {

    private final BlocCodeService blocService;

    public BlocCodeController(BlocCodeService blocService) {
        this.blocService = blocService;
    }

    @GetMapping
    public ResponseEntity<List<BlocCodeDto>> getAllBlocs() {
        return ResponseEntity.ok(blocService.getAllBlocs());
    }

    @GetMapping("/{id}")
    public ResponseEntity<BlocCodeDto> getBlocById(@PathVariable Long id) {
        return ResponseEntity.ok(blocService.getBlocById(id));
    }

    @GetMapping("/element/{elementId}")
    public ResponseEntity<BlocCodeDto> getBlocByElement(@PathVariable Long elementId) {
        return ResponseEntity.ok(blocService.getBlocByElement(elementId));
    }

    @GetMapping("/langage/{langage}")
    public ResponseEntity<List<BlocCodeDto>> getBlocsByLangage(@PathVariable String langage) {
        return ResponseEntity.ok(blocService.getBlocsByLangage(langage));
    }

    @PostMapping
    @PreAuthorize("hasAnyRole('ADMIN', 'FORMATEUR')")
    public ResponseEntity<BlocCodeDto> createBloc(@RequestBody BlocCodeCreateDto createDto) {
        return ResponseEntity.ok(blocService.createBloc(createDto));
    }

    @PutMapping("/{id}")
    @PreAuthorize("hasAnyRole('ADMIN', 'FORMATEUR')")
    public ResponseEntity<BlocCodeDto> updateBloc(@PathVariable Long id,
                                                  @RequestBody BlocCodeCreateDto updateDto) {
        return ResponseEntity.ok(blocService.updateBloc(id, updateDto));
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasAnyRole('ADMIN', 'FORMATEUR')")
    public ResponseEntity<Void> deleteBloc(@PathVariable Long id) {
        blocService.deleteBloc(id);
        return ResponseEntity.noContent().build();
    }
}
