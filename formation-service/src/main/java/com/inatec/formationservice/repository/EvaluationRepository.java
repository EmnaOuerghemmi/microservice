package com.inatec.formationservice.repository;

import com.inatec.formationservice.entity.Evaluation;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface EvaluationRepository extends JpaRepository<Evaluation, Long> {
    List<Evaluation> findByParticipantId(Long participantId);
    List<Evaluation> findBySessionId(Long sessionId);
    List<Evaluation> findByEvaluateurId(Long evaluateurId);
    List<Evaluation> findByType(String type);
    List<Evaluation> findByStatut(String statut);
}
