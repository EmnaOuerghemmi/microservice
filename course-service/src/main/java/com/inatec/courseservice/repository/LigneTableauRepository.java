package com.inatec.courseservice.repository;

import com.inatec.courseservice.entity.LigneTableau;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface LigneTableauRepository extends JpaRepository<LigneTableau, Long> {

    List<LigneTableau> findByTableauIdOrderByOrdreAsc(Long tableauId);

    List<LigneTableau> findByEpinglee(Boolean epinglee);

    List<LigneTableau> findByTableauIdAndEpinglee(Long tableauId, Boolean epinglee);
}
