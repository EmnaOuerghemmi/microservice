package com.inatec.courseservice.repository;

import com.inatec.courseservice.entity.ModuleCours;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ModuleCoursRepository extends JpaRepository<ModuleCours, Long> {

    List<ModuleCours> findByCoursId(Long coursId);

    List<ModuleCours> findByCoursIdOrderByOrdreAsc(Long coursId);
}
