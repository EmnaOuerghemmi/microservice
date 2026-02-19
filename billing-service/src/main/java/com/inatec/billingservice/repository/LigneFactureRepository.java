package com.inatec.billingservice.repository;

import com.inatec.billingservice.entity.LigneFacture;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;

@Repository
public interface LigneFactureRepository extends JpaRepository<LigneFacture, Long> {
    List<LigneFacture> findByFactureId(Long factureId);
    List<LigneFacture> findByTypePrestation(String typePrestation);
    List<LigneFacture> findByDatePrestationBetween(LocalDate debut, LocalDate fin);
    List<LigneFacture> findByReference(String reference);
}
