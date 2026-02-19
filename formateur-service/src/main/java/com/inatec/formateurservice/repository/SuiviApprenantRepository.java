package com.inatec.formateurservice.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import com.inatec.formateurservice.entity.SuiviApprenant;
import java.time.LocalDate;
import java.util.List;

@Repository
public interface SuiviApprenantRepository extends JpaRepository<SuiviApprenant, Long> {
    List<SuiviApprenant> findByFormateurId(Long formateurId);
    List<SuiviApprenant> findByApprenantId(Long apprenantId);
    List<SuiviApprenant> findByStatut(String statut);
    List<SuiviApprenant> findByTypeEntretien(String typeEntretien);
    List<SuiviApprenant> findByNiveauProgression(String niveauProgression);
    List<SuiviApprenant> findByDateSuiviBetween(LocalDate debut, LocalDate fin);
    List<SuiviApprenant> findByDateProchainSuiviBefore(LocalDate date);
}
