package com.inatec.courseservice.repository;

import com.inatec.courseservice.entity.CoursFormateur;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface CoursFormateurRepository extends JpaRepository<CoursFormateur, Long> {

    List<CoursFormateur> findByFormateurId(Long formateurId);

    List<CoursFormateur> findByNiveau(String niveau);

    List<CoursFormateur> findByStatut(String statut);

    List<CoursFormateur> findByVisibilite(String visibilite);

    List<CoursFormateur> findByFormateurIdAndStatut(Long formateurId, String statut);
}
