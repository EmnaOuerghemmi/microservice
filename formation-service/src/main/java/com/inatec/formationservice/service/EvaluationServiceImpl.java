package com.inatec.formationservice.service;

import com.inatec.formationservice.dto.EvaluationCreateDto;
import com.inatec.formationservice.dto.EvaluationDto;
import com.inatec.formationservice.entity.Evaluation;
import com.inatec.formationservice.entity.SessionFormation;
import com.inatec.formationservice.mapper.EvaluationMapper;
import com.inatec.formationservice.repository.EvaluationRepository;
import com.inatec.formationservice.repository.SessionFormationRepository;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class EvaluationServiceImpl implements EvaluationService {
    private final EvaluationRepository evaluationRepository;
    private final SessionFormationRepository sessionRepository;
    private final EvaluationMapper evaluationMapper;
    public EvaluationServiceImpl(EvaluationRepository evaluationRepository, SessionFormationRepository sessionRepository, EvaluationMapper evaluationMapper) {
        this.evaluationRepository = evaluationRepository;
        this.sessionRepository = sessionRepository;
        this.evaluationMapper = evaluationMapper;
    }
    @Override
    public List<EvaluationDto> getAllEvaluations() { return evaluationRepository.findAll().stream().map(evaluationMapper::toDto).collect(Collectors.toList()); }
    @Override
    public EvaluationDto getEvaluationById(Long id) { return evaluationMapper.toDto(evaluationRepository.findById(id).orElseThrow(() -> new RuntimeException("Évaluation non trouvée"))); }
    @Override
    public List<EvaluationDto> getEvaluationsByParticipant(Long participantId) { return evaluationRepository.findByParticipantId(participantId).stream().map(evaluationMapper::toDto).collect(Collectors.toList()); }
    @Override
    public List<EvaluationDto> getEvaluationsBySession(Long sessionId) { return evaluationRepository.findBySessionId(sessionId).stream().map(evaluationMapper::toDto).collect(Collectors.toList()); }
    @Override
    public List<EvaluationDto> getEvaluationsByEvaluateur(Long evaluateurId) { return evaluationRepository.findByEvaluateurId(evaluateurId).stream().map(evaluationMapper::toDto).collect(Collectors.toList()); }
    @Override
    public List<EvaluationDto> getEvaluationsByType(String type) { return evaluationRepository.findByType(type).stream().map(evaluationMapper::toDto).collect(Collectors.toList()); }
    @Override
    public List<EvaluationDto> getEvaluationsByStatut(String statut) { return evaluationRepository.findByStatut(statut).stream().map(evaluationMapper::toDto).collect(Collectors.toList()); }
    @Override
    public EvaluationDto createEvaluation(EvaluationCreateDto dto) {
        Evaluation e = new Evaluation();
        e.setType(dto.getType());
        e.setTitre(dto.getTitre());
        e.setDescription(dto.getDescription());
        e.setNote(dto.getNote());
        e.setNoteMax(dto.getNoteMax());
        e.setDateEvaluation(dto.getDateEvaluation());
        e.setCommentaire(dto.getCommentaire());
        e.setStatut(dto.getStatut());
        e.setParticipantId(dto.getParticipantId());
        e.setEvaluateurId(dto.getEvaluateurId());
        if (dto.getSessionId() != null) {
            SessionFormation s = sessionRepository.findById(dto.getSessionId()).orElseThrow(() -> new RuntimeException("Session non trouvée"));
            e.setSession(s);
        }
        return evaluationMapper.toDto(evaluationRepository.save(e));
    }
    @Override
    public EvaluationDto updateEvaluation(Long id, EvaluationCreateDto dto) {
        Evaluation e = evaluationRepository.findById(id).orElseThrow(() -> new RuntimeException("Évaluation non trouvée"));
        e.setType(dto.getType());
        e.setTitre(dto.getTitre());
        e.setDescription(dto.getDescription());
        e.setNote(dto.getNote());
        e.setNoteMax(dto.getNoteMax());
        e.setDateEvaluation(dto.getDateEvaluation());
        e.setCommentaire(dto.getCommentaire());
        e.setStatut(dto.getStatut());
        e.setParticipantId(dto.getParticipantId());
        e.setEvaluateurId(dto.getEvaluateurId());
        if (dto.getSessionId() != null) {
            SessionFormation s = sessionRepository.findById(dto.getSessionId()).orElseThrow(() -> new RuntimeException("Session non trouvée"));
            e.setSession(s);
        }
        return evaluationMapper.toDto(evaluationRepository.save(e));
    }
    @Override
    public void deleteEvaluation(Long id) { evaluationRepository.deleteById(id); }
}
