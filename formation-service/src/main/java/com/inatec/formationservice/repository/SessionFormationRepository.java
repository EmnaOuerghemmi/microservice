package com.inatec.formationservice.repository;

import com.inatec.formationservice.entity.SessionFormation;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.time.LocalDateTime;
import java.util.List;

@Repository
public interface SessionFormationRepository extends JpaRepository<SessionFormation, Long> {
    List<SessionFormation> findByFormationId(Long formationId);
    List<SessionFormation> findByFormateurId(Long formateurId);
    List<SessionFormation> findByStatut(String statut);
    List<SessionFormation> findByDateDebutAfter(LocalDateTime date);
}
