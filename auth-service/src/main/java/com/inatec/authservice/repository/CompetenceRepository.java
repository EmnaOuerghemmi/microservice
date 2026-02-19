package com.inatec.authservice.repository;

import com.inatec.authservice.entity.Competence;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;
import java.util.Optional;

@Repository
public interface CompetenceRepository extends JpaRepository<Competence, Long> {
    Optional<Competence> findByNom(String nom);
    List<Competence> findByNiveau(String niveau);
    List<Competence> findByDomaine(String domaine);
}
