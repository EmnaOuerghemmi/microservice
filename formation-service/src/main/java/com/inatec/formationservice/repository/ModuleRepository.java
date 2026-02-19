package com.inatec.formationservice.repository;

import com.inatec.formationservice.entity.Module;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface ModuleRepository extends JpaRepository<Module, Long> {
    List<Module> findByFormationIdOrderByOrdreAffichageAsc(Long formationId);
}
