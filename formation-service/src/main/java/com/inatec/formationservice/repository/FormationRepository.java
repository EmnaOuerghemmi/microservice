package com.inatec.formationservice.repository;

import com.inatec.formationservice.entity.Formation;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface FormationRepository extends JpaRepository<Formation, Long> {
    List<Formation> findByFormateurId(Long formateurId);
    List<Formation> findByNiveau(String niveau);
}
