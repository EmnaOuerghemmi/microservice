package com.inatec.formationservice.service;

import com.inatec.formationservice.dto.InscriptionCreateDto;
import com.inatec.formationservice.dto.InscriptionDto;
import com.inatec.formationservice.entity.Inscription;
import com.inatec.formationservice.entity.SessionFormation;
import com.inatec.formationservice.mapper.InscriptionMapper;
import com.inatec.formationservice.repository.InscriptionRepository;
import com.inatec.formationservice.repository.SessionFormationRepository;
import org.springframework.stereotype.Service;
import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class InscriptionServiceImpl implements InscriptionService {
    private final InscriptionRepository inscriptionRepository;
    private final SessionFormationRepository sessionRepository;
    private final InscriptionMapper inscriptionMapper;
    public InscriptionServiceImpl(InscriptionRepository inscriptionRepository, SessionFormationRepository sessionRepository, InscriptionMapper inscriptionMapper) {
        this.inscriptionRepository = inscriptionRepository;
        this.sessionRepository = sessionRepository;
        this.inscriptionMapper = inscriptionMapper;
    }
    @Override
    public List<InscriptionDto> getAllInscriptions() {
        return inscriptionRepository.findAll().stream().map(inscriptionMapper::toDto).collect(Collectors.toList());
    }
    @Override
    public InscriptionDto getInscriptionById(Long id) {
        return inscriptionMapper.toDto(inscriptionRepository.findById(id).orElseThrow(() -> new RuntimeException("Inscription non trouvée")));
    }
    @Override
    public List<InscriptionDto> getInscriptionsByParticipant(Long participantId) {
        return inscriptionRepository.findByParticipantId(participantId).stream().map(inscriptionMapper::toDto).collect(Collectors.toList());
    }
    @Override
    public List<InscriptionDto> getInscriptionsBySession(Long sessionId) {
        return inscriptionRepository.findBySessionId(sessionId).stream().map(inscriptionMapper::toDto).collect(Collectors.toList());
    }
    @Override
    public List<InscriptionDto> getInscriptionsByStatut(String statut) {
        return inscriptionRepository.findByStatut(statut).stream().map(inscriptionMapper::toDto).collect(Collectors.toList());
    }
    @Override
    public InscriptionDto createInscription(InscriptionCreateDto dto) {
        List<Inscription> existing = inscriptionRepository.findByParticipantIdAndSessionId(dto.getParticipantId(), dto.getSessionId());
        if (!existing.isEmpty()) throw new RuntimeException("Le participant est déjà inscrit à cette session");
        Inscription i = new Inscription();
        i.setStatut(dto.getStatut());
        i.setCommentaire(dto.getCommentaire());
        i.setParticipantId(dto.getParticipantId());
        if (dto.getSessionId() != null) {
            SessionFormation s = sessionRepository.findById(dto.getSessionId()).orElseThrow(() -> new RuntimeException("Session non trouvée"));
            i.setSession(s);
        }
        return inscriptionMapper.toDto(inscriptionRepository.save(i));
    }
    @Override
    public InscriptionDto updateInscription(Long id, InscriptionCreateDto dto) {
        Inscription i = inscriptionRepository.findById(id).orElseThrow(() -> new RuntimeException("Inscription non trouvée"));
        i.setStatut(dto.getStatut());
        i.setCommentaire(dto.getCommentaire());
        i.setParticipantId(dto.getParticipantId());
        if (dto.getSessionId() != null) {
            SessionFormation s = sessionRepository.findById(dto.getSessionId()).orElseThrow(() -> new RuntimeException("Session non trouvée"));
            i.setSession(s);
        }
        return inscriptionMapper.toDto(inscriptionRepository.save(i));
    }
    @Override
    public InscriptionDto confirmInscription(Long id) {
        Inscription i = inscriptionRepository.findById(id).orElseThrow(() -> new RuntimeException("Inscription non trouvée"));
        i.setStatut("Confirmée");
        i.setDateConfirmation(LocalDateTime.now());
        return inscriptionMapper.toDto(inscriptionRepository.save(i));
    }
    @Override
    public void deleteInscription(Long id) { inscriptionRepository.deleteById(id); }
}
