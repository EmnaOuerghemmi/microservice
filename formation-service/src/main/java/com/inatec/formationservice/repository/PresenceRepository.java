package com.inatec.formationservice.repository;

import com.inatec.formationservice.entity.Presence;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.time.LocalDate;
import java.util.List;

@Repository
public interface PresenceRepository extends JpaRepository<Presence, Long> {
    List<Presence> findByParticipantId(Long participantId);
    List<Presence> findBySessionId(Long sessionId);
    List<Presence> findByDate(LocalDate date);
    List<Presence> findByStatut(String statut);
    List<Presence> findBySessionIdAndDate(Long sessionId, LocalDate date);
    List<Presence> findByParticipantIdAndSessionId(Long participantId, Long sessionId);
}
