package com.inatec.formateurservice.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import com.inatec.formateurservice.dto.MessagerieFormateurCreateDto;
import com.inatec.formateurservice.dto.MessagerieFormateurDto;
import com.inatec.formateurservice.service.MessagerieFormateurService;

import java.util.List;

@RestController
@RequestMapping("/api/formateurs/messagerie")
public class MessagerieFormateurController {

    private final MessagerieFormateurService messagerieService;

    public MessagerieFormateurController(MessagerieFormateurService messagerieService) {
        this.messagerieService = messagerieService;
    }

    @GetMapping
    public ResponseEntity<List<MessagerieFormateurDto>> getAllMessages() {
        return ResponseEntity.ok(messagerieService.getAllMessages());
    }

    @GetMapping("/{id}")
    public ResponseEntity<MessagerieFormateurDto> getMessageById(@PathVariable Long id) {
        return ResponseEntity.ok(messagerieService.getMessageById(id));
    }

    @GetMapping("/formateur/{formateurId}")
    public ResponseEntity<List<MessagerieFormateurDto>> getMessagesByFormateur(@PathVariable Long formateurId) {
        return ResponseEntity.ok(messagerieService.getMessagesByFormateur(formateurId));
    }

    @GetMapping("/destinataire/{destinataireId}")
    public ResponseEntity<List<MessagerieFormateurDto>> getMessagesByDestinataire(@PathVariable Long destinataireId) {
        return ResponseEntity.ok(messagerieService.getMessagesByDestinataire(destinataireId));
    }

    @GetMapping("/non-lus/{destinataireId}")
    public ResponseEntity<List<MessagerieFormateurDto>> getMessagesNonLus(@PathVariable Long destinataireId) {
        return ResponseEntity.ok(messagerieService.getMessagesNonLus(destinataireId));
    }

    @PostMapping
    public ResponseEntity<MessagerieFormateurDto> createMessage(@RequestBody MessagerieFormateurCreateDto createDto) {
        return ResponseEntity.ok(messagerieService.createMessage(createDto));
    }

    @PutMapping("/{id}")
    public ResponseEntity<MessagerieFormateurDto> updateMessage(@PathVariable Long id, @RequestBody MessagerieFormateurCreateDto updateDto) {
        return ResponseEntity.ok(messagerieService.updateMessage(id, updateDto));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteMessage(@PathVariable Long id) {
        messagerieService.deleteMessage(id);
        return ResponseEntity.noContent().build();
    }

    @PutMapping("/{id}/lire")
    public ResponseEntity<MessagerieFormateurDto> marquerCommeLu(@PathVariable Long id) {
        return ResponseEntity.ok(messagerieService.marquerCommeLu(id));
    }

    @PutMapping("/{id}/archiver")
    public ResponseEntity<MessagerieFormateurDto> archiverMessage(@PathVariable Long id) {
        return ResponseEntity.ok(messagerieService.archiverMessage(id));
    }
}
