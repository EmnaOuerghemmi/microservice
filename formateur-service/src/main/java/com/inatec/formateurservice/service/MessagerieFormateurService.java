package com.inatec.formateurservice.service;

import com.inatec.formateurservice.dto.MessagerieFormateurCreateDto;
import com.inatec.formateurservice.dto.MessagerieFormateurDto;
import java.util.List;

public interface MessagerieFormateurService {
    List<MessagerieFormateurDto> getAllMessages();
    MessagerieFormateurDto getMessageById(Long id);
    List<MessagerieFormateurDto> getMessagesByFormateur(Long formateurId);
    List<MessagerieFormateurDto> getMessagesByDestinataire(Long destinataireId);
    List<MessagerieFormateurDto> getMessagesNonLus(Long destinataireId);
    MessagerieFormateurDto createMessage(MessagerieFormateurCreateDto createDto);
    MessagerieFormateurDto updateMessage(Long id, MessagerieFormateurCreateDto updateDto);
    void deleteMessage(Long id);
    MessagerieFormateurDto marquerCommeLu(Long id);
    MessagerieFormateurDto archiverMessage(Long id);
}
