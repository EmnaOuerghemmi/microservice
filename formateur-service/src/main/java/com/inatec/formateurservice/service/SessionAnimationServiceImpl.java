package com.inatec.formateurservice.service;

import org.springframework.stereotype.Service;
import com.inatec.formateurservice.entity.Formateur;
import com.inatec.formateurservice.entity.SessionAnimation;
import com.inatec.formateurservice.repository.FormateurRepository;
import com.inatec.formateurservice.repository.SessionAnimationRepository;
import com.inatec.formateurservice.dto.SessionAnimationCreateDto;
import com.inatec.formateurservice.dto.SessionAnimationDto;
import com.inatec.formateurservice.mapper.SessionAnimationMapper;

import java.time.LocalDate;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class SessionAnimationServiceImpl implements SessionAnimationService {

    private final SessionAnimationRepository sessionRepository;
    private final FormateurRepository formateurRepository;
    private final SessionAnimationMapper sessionMapper;

    public SessionAnimationServiceImpl(SessionAnimationRepository sessionRepository,
                                      FormateurRepository formateurRepository,
                                      SessionAnimationMapper sessionMapper) {
        this.sessionRepository = sessionRepository;
        this.formateurRepository = formateurRepository;
        this.sessionMapper = sessionMapper;
    }

    @Override
    public List<SessionAnimationDto> getAllSessions() {
        return sessionRepository.findAll().stream()
                .map(sessionMapper::toDto)
                .collect(Collectors.toList());
    }

    @Override
    public SessionAnimationDto getSessionById(Long id) {
        SessionAnimation session = sessionRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Session non trouvée avec l'id: " + id));
        return sessionMapper.toDto(session);
    }

    @Override
    public List<SessionAnimationDto> getSessionsByFormateur(Long formateurId) {
        return sessionRepository.findByFormateurId(formateurId).stream()
                .map(sessionMapper::toDto)
                .collect(Collectors.toList());
    }

    @Override
    public List<SessionAnimationDto> getSessionsByModule(Long moduleId) {
        return sessionRepository.findByModuleId(moduleId).stream()
                .map(sessionMapper::toDto)
                .collect(Collectors.toList());
    }

    @Override
    public List<SessionAnimationDto> getSessionsByDate(LocalDate dateSession) {
        return sessionRepository.findByDateSession(dateSession).stream()
                .map(sessionMapper::toDto)
                .collect(Collectors.toList());
    }

    @Override
    public List<SessionAnimationDto> getSessionsByStatut(String statut) {
        return sessionRepository.findByStatut(statut).stream()
                .map(sessionMapper::toDto)
                .collect(Collectors.toList());
    }

    @Override
    public SessionAnimationDto createSession(SessionAnimationCreateDto createDto) {
        SessionAnimation session = new SessionAnimation();
        session.setDateSession(createDto.getDateSession());
        session.setHeureDebut(createDto.getHeureDebut());
        session.setHeureFin(createDto.getHeureFin());
        session.setTypeSession(createDto.getTypeSession());
        session.setSalle(createDto.getSalle());
        session.setLienVisio(createDto.getLienVisio());
        session.setParticipants(createDto.getParticipants());
        session.setNombreParticipants(createDto.getNombreParticipants());
        session.setStatut(createDto.getStatut());
        session.setCommentaire(createDto.getCommentaire());
        session.setCompteRendu(createDto.getCompteRendu());
        session.setModuleId(createDto.getModuleId());

        if (createDto.getFormateurId() != null) {
            Formateur formateur = formateurRepository.findById(createDto.getFormateurId())
                    .orElseThrow(() -> new RuntimeException("Formateur non trouvé"));
            session.setFormateur(formateur);
        }

        SessionAnimation saved = sessionRepository.save(session);
        return sessionMapper.toDto(saved);
    }

    @Override
    public SessionAnimationDto updateSession(Long id, SessionAnimationCreateDto updateDto) {
        SessionAnimation session = sessionRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Session non trouvée avec l'id: " + id));

        session.setDateSession(updateDto.getDateSession());
        session.setHeureDebut(updateDto.getHeureDebut());
        session.setHeureFin(updateDto.getHeureFin());
        session.setTypeSession(updateDto.getTypeSession());
        session.setSalle(updateDto.getSalle());
        session.setLienVisio(updateDto.getLienVisio());
        session.setParticipants(updateDto.getParticipants());
        session.setNombreParticipants(updateDto.getNombreParticipants());
        session.setStatut(updateDto.getStatut());
        session.setCommentaire(updateDto.getCommentaire());
        session.setCompteRendu(updateDto.getCompteRendu());
        session.setModuleId(updateDto.getModuleId());

        if (updateDto.getFormateurId() != null) {
            Formateur formateur = formateurRepository.findById(updateDto.getFormateurId())
                    .orElseThrow(() -> new RuntimeException("Formateur non trouvé"));
            session.setFormateur(formateur);
        }

        SessionAnimation updated = sessionRepository.save(session);
        return sessionMapper.toDto(updated);
    }

    @Override
    public void deleteSession(Long id) {
        sessionRepository.deleteById(id);
    }
}
