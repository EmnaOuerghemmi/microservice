package com.inatec.formationservice.service;
import com.inatec.formationservice.dto.PresenceCreateDto;
import com.inatec.formationservice.dto.PresenceDto;
import java.time.LocalDate;
import java.util.List;
public interface PresenceService {
    List<PresenceDto> getAllPresences();
    PresenceDto getPresenceById(Long id);
    List<PresenceDto> getPresencesByParticipant(Long participantId);
    List<PresenceDto> getPresencesBySession(Long sessionId);
    List<PresenceDto> getPresencesByDate(LocalDate date);
    List<PresenceDto> getPresencesByStatut(String statut);
    List<PresenceDto> getPresencesBySessionAndDate(Long sessionId, LocalDate date);
    PresenceDto createPresence(PresenceCreateDto createDto);
    PresenceDto updatePresence(Long id, PresenceCreateDto updateDto);
    void deletePresence(Long id);
}
