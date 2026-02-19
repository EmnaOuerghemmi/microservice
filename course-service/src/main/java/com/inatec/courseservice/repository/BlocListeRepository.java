package com.inatec.courseservice.repository;

import com.inatec.courseservice.entity.BlocListe;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface BlocListeRepository extends JpaRepository<BlocListe, Long> {

    Optional<BlocListe> findByElementId(Long elementId);

    List<BlocListe> findByType(String type);

    List<BlocListe> findByImbriquee(Boolean imbriquee);
}
