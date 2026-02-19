package com.inatec.formateurservice.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import com.inatec.formateurservice.entity.DisponibiliteFormateur;
import java.util.List;

@Repository
public interface DisponibiliteFormateurRepository extends JpaRepository<DisponibiliteFormateur, Long> {
    List<DisponibiliteFormateur> findByFormateurId(Long formateurId);
    List<DisponibiliteFormateur> findByJourSemaine(String jourSemaine);
    List<DisponibiliteFormateur> findByFormateurIdAndJourSemaine(Long formateurId, String jourSemaine);
    List<DisponibiliteFormateur> findByTypeDisponibilite(String typeDisponibilite);
}
