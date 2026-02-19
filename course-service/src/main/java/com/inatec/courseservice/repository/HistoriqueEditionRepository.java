package com.inatec.courseservice.repository;

import com.inatec.courseservice.entity.HistoriqueEdition;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;

@Repository
public interface HistoriqueEditionRepository extends JpaRepository<HistoriqueEdition, Long> {

    List<HistoriqueEdition> findByCoursIdOrderByDateActionDesc(Long coursId);

    List<HistoriqueEdition> findByUtilisateurIdOrderByDateActionDesc(Long utilisateurId);

    List<HistoriqueEdition> findByAction(String action);

    List<HistoriqueEdition> findByEntityType(String entityType);

    List<HistoriqueEdition> findByDateActionAfter(LocalDateTime date);
}
