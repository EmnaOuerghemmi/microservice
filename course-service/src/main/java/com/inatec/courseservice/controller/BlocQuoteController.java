package com.inatec.courseservice.controller;

import com.inatec.courseservice.dto.BlocQuoteCreateDto;
import com.inatec.courseservice.dto.BlocQuoteDto;
import com.inatec.courseservice.service.BlocQuoteService;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/blocs-quote")
public class BlocQuoteController {

    private final BlocQuoteService blocService;

    public BlocQuoteController(BlocQuoteService blocService) {
        this.blocService = blocService;
    }

    @GetMapping
    public ResponseEntity<List<BlocQuoteDto>> getAllBlocs() {
        return ResponseEntity.ok(blocService.getAllBlocs());
    }

    @GetMapping("/{id}")
    public ResponseEntity<BlocQuoteDto> getBlocById(@PathVariable Long id) {
        return ResponseEntity.ok(blocService.getBlocById(id));
    }

    @GetMapping("/element/{elementId}")
    public ResponseEntity<BlocQuoteDto> getBlocByElement(@PathVariable Long elementId) {
        return ResponseEntity.ok(blocService.getBlocByElement(elementId));
    }

    @GetMapping("/auteur/{auteur}")
    public ResponseEntity<List<BlocQuoteDto>> getBlocsByAuteur(@PathVariable String auteur) {
        return ResponseEntity.ok(blocService.getBlocsByAuteur(auteur));
    }

    @PostMapping
    @PreAuthorize("hasAnyRole('ADMIN', 'FORMATEUR')")
    public ResponseEntity<BlocQuoteDto> createBloc(@RequestBody BlocQuoteCreateDto createDto) {
        return ResponseEntity.ok(blocService.createBloc(createDto));
    }

    @PutMapping("/{id}")
    @PreAuthorize("hasAnyRole('ADMIN', 'FORMATEUR')")
    public ResponseEntity<BlocQuoteDto> updateBloc(@PathVariable Long id,
                                                   @RequestBody BlocQuoteCreateDto updateDto) {
        return ResponseEntity.ok(blocService.updateBloc(id, updateDto));
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasAnyRole('ADMIN', 'FORMATEUR')")
    public ResponseEntity<Void> deleteBloc(@PathVariable Long id) {
        blocService.deleteBloc(id);
        return ResponseEntity.noContent().build();
    }
}
