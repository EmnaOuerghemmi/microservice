package com.inatec.courseservice.repository;

import com.inatec.courseservice.entity.ActivitePedagogique;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ActivitePedagogiqueRepository extends JpaRepository<ActivitePedagogique, Long> {

    List<ActivitePedagogique> findByModuleId(Long moduleId);

    List<ActivitePedagogique> findByType(String type);

    List<ActivitePedagogique> findByDifficulte(String difficulte);

    List<ActivitePedagogique> findByModuleIdOrderByOrdreAsc(Long moduleId);
}
