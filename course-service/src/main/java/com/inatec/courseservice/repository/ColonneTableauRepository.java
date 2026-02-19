package com.inatec.courseservice.repository;

import com.inatec.courseservice.entity.ColonneTableau;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ColonneTableauRepository extends JpaRepository<ColonneTableau, Long> {

    List<ColonneTableau> findByTableauIdOrderByOrdreAsc(Long tableauId);

    List<ColonneTableau> findByType(String type);

    List<ColonneTableau> findByObligatoire(Boolean obligatoire);
}
