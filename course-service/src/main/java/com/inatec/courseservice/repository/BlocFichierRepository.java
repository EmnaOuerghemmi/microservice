package com.inatec.courseservice.repository;

import com.inatec.courseservice.entity.BlocFichier;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface BlocFichierRepository extends JpaRepository<BlocFichier, Long> {

    Optional<BlocFichier> findByElementId(Long elementId);

    List<BlocFichier> findByType(String type);

    List<BlocFichier> findByTelechargeable(Boolean telechargeable);
}
