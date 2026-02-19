package com.inatec.formationservice.repository;

import com.inatec.formationservice.entity.Ressource;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface RessourceRepository extends JpaRepository<Ressource, Long> {
    List<Ressource> findByModuleId(Long moduleId);
    List<Ressource> findByAuteurId(Long auteurId);
    List<Ressource> findByType(String type);
}
