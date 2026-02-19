package com.inatec.courseservice.repository;

import com.inatec.courseservice.entity.SupportCours;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface SupportCoursRepository extends JpaRepository<SupportCours, Long> {

    List<SupportCours> findByCoursId(Long coursId);

    List<SupportCours> findByCoursIdOrderByOrdreAsc(Long coursId);

    List<SupportCours> findByTypeSupport(String typeSupport);

    List<SupportCours> findByFormat(String format);

    List<SupportCours> findByInteractif(Boolean interactif);

    List<SupportCours> findByTelecharable(Boolean telecharable);
}
