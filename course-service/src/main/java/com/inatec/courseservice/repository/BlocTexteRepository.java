package com.inatec.courseservice.repository;

import com.inatec.courseservice.entity.BlocTexte;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface BlocTexteRepository extends JpaRepository<BlocTexte, Long> {

    Optional<BlocTexte> findByElementId(Long elementId);

    List<BlocTexte> findByPolice(String police);

    List<BlocTexte> findByAlignement(String alignement);
}
