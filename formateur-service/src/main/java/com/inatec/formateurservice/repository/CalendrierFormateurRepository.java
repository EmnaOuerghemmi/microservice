package com.inatec.formateurservice.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import com.inatec.formateurservice.entity.CalendrierFormateur;
import java.util.List;

@Repository
public interface CalendrierFormateurRepository extends JpaRepository<CalendrierFormateur, Long> {
    List<CalendrierFormateur> findByFormateurId(Long formateurId);
    List<CalendrierFormateur> findByType(String type);
    List<CalendrierFormateur> findByPartage(Boolean partage);
}
