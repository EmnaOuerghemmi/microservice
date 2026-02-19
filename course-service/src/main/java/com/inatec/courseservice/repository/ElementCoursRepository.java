package com.inatec.courseservice.repository;

import com.inatec.courseservice.entity.ElementCours;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ElementCoursRepository extends JpaRepository<ElementCours, Long> {

    List<ElementCours> findByModuleIdOrderByOrdreAsc(Long moduleId);

    List<ElementCours> findByType(String type);

    List<ElementCours> findByVisible(Boolean visible);

    List<ElementCours> findByModuleIdAndVisible(Long moduleId, Boolean visible);
}
