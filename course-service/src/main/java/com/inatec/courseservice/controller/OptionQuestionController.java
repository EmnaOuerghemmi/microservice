package com.inatec.courseservice.controller;

import com.inatec.courseservice.dto.OptionQuestionCreateDto;
import com.inatec.courseservice.dto.OptionQuestionDto;
import com.inatec.courseservice.service.OptionQuestionService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/options-question")
public class OptionQuestionController {

    private final OptionQuestionService optionService;

    public OptionQuestionController(OptionQuestionService optionService) {
        this.optionService = optionService;
    }

    @GetMapping
    public ResponseEntity<List<OptionQuestionDto>> getAllOptions() {
        return ResponseEntity.ok(optionService.getAllOptions());
    }

    @GetMapping("/{id}")
    public ResponseEntity<OptionQuestionDto> getOptionById(@PathVariable Long id) {
        return ResponseEntity.ok(optionService.getOptionById(id));
    }

    @GetMapping("/question/{questionId}")
    public ResponseEntity<List<OptionQuestionDto>> getOptionsByQuestion(@PathVariable Long questionId) {
        return ResponseEntity.ok(optionService.getOptionsByQuestion(questionId));
    }

    @GetMapping("/question/{questionId}/correctes")
    public ResponseEntity<List<OptionQuestionDto>> getCorrectOptions(@PathVariable Long questionId) {
        return ResponseEntity.ok(optionService.getCorrectOptions(questionId));
    }

    @PostMapping
    @PreAuthorize("hasAnyRole('ADMIN', 'FORMATEUR')")
    public ResponseEntity<OptionQuestionDto> createOption(@RequestBody OptionQuestionCreateDto createDto) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(optionService.createOption(createDto));
    }

    @PutMapping("/{id}")
    @PreAuthorize("hasAnyRole('ADMIN', 'FORMATEUR')")
    public ResponseEntity<OptionQuestionDto> updateOption(@PathVariable Long id,
                                                          @RequestBody OptionQuestionCreateDto updateDto) {
        return ResponseEntity.ok(optionService.updateOption(id, updateDto));
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasAnyRole('ADMIN', 'FORMATEUR')")
    public ResponseEntity<Void> deleteOption(@PathVariable Long id) {
        optionService.deleteOption(id);
        return ResponseEntity.noContent().build();
    }
}
