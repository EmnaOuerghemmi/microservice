package com.inatec.formationservice.repository;

import com.inatec.formationservice.entity.Inscription;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface InscriptionRepository extends JpaRepository<Inscription, Long> {
    List<Inscription> findByParticipantId(Long participantId);
    List<Inscription> findBySessionId(Long sessionId);
    List<Inscription> findByStatut(String statut);
    List<Inscription> findByParticipantIdAndSessionId(Long participantId, Long sessionId);
}
