package com.inatec.formationservice.service;

import com.inatec.formationservice.dto.SessionFormationCreateDto;
import com.inatec.formationservice.dto.SessionFormationDto;
import com.inatec.formationservice.entity.Formation;
import com.inatec.formationservice.entity.SessionFormation;
import com.inatec.formationservice.mapper.SessionFormationMapper;
import com.inatec.formationservice.repository.FormationRepository;
import com.inatec.formationservice.repository.SessionFormationRepository;
import org.springframework.stereotype.Service;
import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class SessionFormationServiceImpl implements SessionFormationService {
    private final SessionFormationRepository sessionRepository;
    private final FormationRepository formationRepository;
    private final SessionFormationMapper sessionMapper;
    public SessionFormationServiceImpl(SessionFormationRepository sessionRepository, FormationRepository formationRepository, SessionFormationMapper sessionMapper) {
        this.sessionRepository = sessionRepository;
        this.formationRepository = formationRepository;
        this.sessionMapper = sessionMapper;
    }
    @Override
    public List<SessionFormationDto> getAllSessions() {
        return sessionRepository.findAll().stream().map(sessionMapper::toDto).collect(Collectors.toList());
    }
    @Override
    public SessionFormationDto getSessionById(Long id) {
        return sessionMapper.toDto(sessionRepository.findById(id).orElseThrow(() -> new RuntimeException("Session non trouvée")));
    }
    @Override
    public List<SessionFormationDto> getSessionsByFormation(Long formationId) {
        return sessionRepository.findByFormationId(formationId).stream().map(sessionMapper::toDto).collect(Collectors.toList());
    }
    @Override
    public List<SessionFormationDto> getSessionsByFormateur(Long formateurId) {
        return sessionRepository.findByFormateurId(formateurId).stream().map(sessionMapper::toDto).collect(Collectors.toList());
    }
    @Override
    public List<SessionFormationDto> getSessionsByStatut(String statut) {
        return sessionRepository.findByStatut(statut).stream().map(sessionMapper::toDto).collect(Collectors.toList());
    }
    @Override
    public List<SessionFormationDto> getUpcomingSessions() {
        return sessionRepository.findByDateDebutAfter(LocalDateTime.now()).stream().map(sessionMapper::toDto).collect(Collectors.toList());
    }
    @Override
    public SessionFormationDto createSession(SessionFormationCreateDto dto) {
        SessionFormation s = new SessionFormation();
        s.setDateDebut(dto.getDateDebut());
        s.setDateFin(dto.getDateFin());
        s.setLieu(dto.getLieu());
        s.setNombrePlacesDisponibles(dto.getNombrePlacesDisponibles());
        s.setStatut(dto.getStatut());
        s.setFormateurId(dto.getFormateurId());
        if (dto.getFormationId() != null) {
            Formation f = formationRepository.findById(dto.getFormationId()).orElseThrow(() -> new RuntimeException("Formation non trouvée"));
            s.setFormation(f);
        }
        return sessionMapper.toDto(sessionRepository.save(s));
    }
    @Override
    public SessionFormationDto updateSession(Long id, SessionFormationCreateDto dto) {
        SessionFormation s = sessionRepository.findById(id).orElseThrow(() -> new RuntimeException("Session non trouvée"));
        s.setDateDebut(dto.getDateDebut());
        s.setDateFin(dto.getDateFin());
        s.setLieu(dto.getLieu());
        s.setNombrePlacesDisponibles(dto.getNombrePlacesDisponibles());
        s.setStatut(dto.getStatut());
        s.setFormateurId(dto.getFormateurId());
        if (dto.getFormationId() != null) {
            Formation f = formationRepository.findById(dto.getFormationId()).orElseThrow(() -> new RuntimeException("Formation non trouvée"));
            s.setFormation(f);
        }
        return sessionMapper.toDto(sessionRepository.save(s));
    }
    @Override
    public void deleteSession(Long id) { sessionRepository.deleteById(id); }
}
