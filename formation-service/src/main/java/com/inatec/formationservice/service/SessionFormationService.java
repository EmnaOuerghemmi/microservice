package com.inatec.formationservice.service;
import com.inatec.formationservice.dto.SessionFormationCreateDto;
import com.inatec.formationservice.dto.SessionFormationDto;
import java.util.List;
public interface SessionFormationService {
    List<SessionFormationDto> getAllSessions();
    SessionFormationDto getSessionById(Long id);
    List<SessionFormationDto> getSessionsByFormation(Long formationId);
    List<SessionFormationDto> getSessionsByFormateur(Long formateurId);
    List<SessionFormationDto> getSessionsByStatut(String statut);
    List<SessionFormationDto> getUpcomingSessions();
    SessionFormationDto createSession(SessionFormationCreateDto createDto);
    SessionFormationDto updateSession(Long id, SessionFormationCreateDto updateDto);
    void deleteSession(Long id);
}
