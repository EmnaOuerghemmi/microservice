package com.inatec.billingservice.repository;

import com.inatec.billingservice.entity.FactureFormateur;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;

@Repository
public interface FactureFormateurRepository extends JpaRepository<FactureFormateur, Long> {
    List<FactureFormateur> findByFormateurId(Long formateurId);
    List<FactureFormateur> findByStatut(String statut);
    List<FactureFormateur> findByPeriode(String periode);
    List<FactureFormateur> findByDateEmissionBetween(LocalDate debut, LocalDate fin);
    FactureFormateur findByNumeroFacture(String numeroFacture);
}
