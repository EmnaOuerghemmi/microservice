package com.inatec.formateurservice.service;

import com.inatec.formateurservice.dto.SessionAnimationCreateDto;
import com.inatec.formateurservice.dto.SessionAnimationDto;
import java.time.LocalDate;
import java.util.List;

public interface SessionAnimationService {
    List<SessionAnimationDto> getAllSessions();
    SessionAnimationDto getSessionById(Long id);
    List<SessionAnimationDto> getSessionsByFormateur(Long formateurId);
    List<SessionAnimationDto> getSessionsByModule(Long moduleId);
    List<SessionAnimationDto> getSessionsByDate(LocalDate dateSession);
    List<SessionAnimationDto> getSessionsByStatut(String statut);
    SessionAnimationDto createSession(SessionAnimationCreateDto createDto);
    SessionAnimationDto updateSession(Long id, SessionAnimationCreateDto updateDto);
    void deleteSession(Long id);
}
