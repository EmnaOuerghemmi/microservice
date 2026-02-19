package com.inatec.courseservice.repository;

import com.inatec.courseservice.entity.Formule;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface FormuleRepository extends JpaRepository<Formule, Long> {

    List<Formule> findByTableauId(Long tableauId);

    Optional<Formule> findByCelluleCible(String celluleCible);

    List<Formule> findByActif(Boolean actif);

    List<Formule> findByTableauIdAndActif(Long tableauId, Boolean actif);
}
