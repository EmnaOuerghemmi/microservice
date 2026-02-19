package com.inatec.formateurservice.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import com.inatec.formateurservice.entity.SessionAnimation;
import java.time.LocalDate;
import java.util.List;

@Repository
public interface SessionAnimationRepository extends JpaRepository<SessionAnimation, Long> {
    List<SessionAnimation> findByFormateurId(Long formateurId);
    List<SessionAnimation> findByModuleId(Long moduleId);
    List<SessionAnimation> findByDateSession(LocalDate dateSession);
    List<SessionAnimation> findByStatut(String statut);
    List<SessionAnimation> findByTypeSession(String typeSession);
    List<SessionAnimation> findByDateSessionBetween(LocalDate debut, LocalDate fin);
}
