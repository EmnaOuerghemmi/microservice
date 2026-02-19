package com.inatec.courseservice.repository;

import com.inatec.courseservice.entity.TableauInteractif;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface TableauInteractifRepository extends JpaRepository<TableauInteractif, Long> {

    List<TableauInteractif> findByCoursId(Long coursId);

    List<TableauInteractif> findByPartage(Boolean partage);

    List<TableauInteractif> findByModeEdition(String modeEdition);
}
