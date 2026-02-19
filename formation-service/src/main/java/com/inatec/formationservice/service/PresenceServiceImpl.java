package com.inatec.formationservice.service;

import com.inatec.formationservice.dto.PresenceCreateDto;
import com.inatec.formationservice.dto.PresenceDto;
import com.inatec.formationservice.entity.Presence;
import com.inatec.formationservice.entity.SessionFormation;
import com.inatec.formationservice.mapper.PresenceMapper;
import com.inatec.formationservice.repository.PresenceRepository;
import com.inatec.formationservice.repository.SessionFormationRepository;
import org.springframework.stereotype.Service;
import java.time.LocalDate;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class PresenceServiceImpl implements PresenceService {
    private final PresenceRepository presenceRepository;
    private final SessionFormationRepository sessionRepository;
    private final PresenceMapper presenceMapper;
    public PresenceServiceImpl(PresenceRepository presenceRepository, SessionFormationRepository sessionRepository, PresenceMapper presenceMapper) {
        this.presenceRepository = presenceRepository;
        this.sessionRepository = sessionRepository;
        this.presenceMapper = presenceMapper;
    }
    @Override
    public List<PresenceDto> getAllPresences() { return presenceRepository.findAll().stream().map(presenceMapper::toDto).collect(Collectors.toList()); }
    @Override
    public PresenceDto getPresenceById(Long id) { return presenceMapper.toDto(presenceRepository.findById(id).orElseThrow(() -> new RuntimeException("Présence non trouvée"))); }
    @Override
    public List<PresenceDto> getPresencesByParticipant(Long participantId) { return presenceRepository.findByParticipantId(participantId).stream().map(presenceMapper::toDto).collect(Collectors.toList()); }
    @Override
    public List<PresenceDto> getPresencesBySession(Long sessionId) { return presenceRepository.findBySessionId(sessionId).stream().map(presenceMapper::toDto).collect(Collectors.toList()); }
    @Override
    public List<PresenceDto> getPresencesByDate(LocalDate date) { return presenceRepository.findByDate(date).stream().map(presenceMapper::toDto).collect(Collectors.toList()); }
    @Override
    public List<PresenceDto> getPresencesByStatut(String statut) { return presenceRepository.findByStatut(statut).stream().map(presenceMapper::toDto).collect(Collectors.toList()); }
    @Override
    public List<PresenceDto> getPresencesBySessionAndDate(Long sessionId, LocalDate date) { return presenceRepository.findBySessionIdAndDate(sessionId, date).stream().map(presenceMapper::toDto).collect(Collectors.toList()); }
    @Override
    public PresenceDto createPresence(PresenceCreateDto dto) {
        Presence p = new Presence();
        p.setDate(dto.getDate());
        p.setStatut(dto.getStatut());
        p.setRemarque(dto.getRemarque());
        p.setHeureArrivee(dto.getHeureArrivee());
        p.setHeureDepart(dto.getHeureDepart());
        p.setParticipantId(dto.getParticipantId());
        if (dto.getSessionId() != null) {
            SessionFormation s = sessionRepository.findById(dto.getSessionId()).orElseThrow(() -> new RuntimeException("Session non trouvée"));
            p.setSession(s);
        }
        return presenceMapper.toDto(presenceRepository.save(p));
    }
    @Override
    public PresenceDto updatePresence(Long id, PresenceCreateDto dto) {
        Presence p = presenceRepository.findById(id).orElseThrow(() -> new RuntimeException("Présence non trouvée"));
        p.setDate(dto.getDate());
        p.setStatut(dto.getStatut());
        p.setRemarque(dto.getRemarque());
        p.setHeureArrivee(dto.getHeureArrivee());
        p.setHeureDepart(dto.getHeureDepart());
        p.setParticipantId(dto.getParticipantId());
        if (dto.getSessionId() != null) {
            SessionFormation s = sessionRepository.findById(dto.getSessionId()).orElseThrow(() -> new RuntimeException("Session non trouvée"));
            p.setSession(s);
        }
        return presenceMapper.toDto(presenceRepository.save(p));
    }
    @Override
    public void deletePresence(Long id) { presenceRepository.deleteById(id); }
}
