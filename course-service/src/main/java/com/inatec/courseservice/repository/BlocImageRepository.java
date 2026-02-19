package com.inatec.courseservice.repository;

import com.inatec.courseservice.entity.BlocImage;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface BlocImageRepository extends JpaRepository<BlocImage, Long> {

    Optional<BlocImage> findByElementId(Long elementId);

    List<BlocImage> findByAlignement(String alignement);

    List<BlocImage> findByZoomActive(Boolean zoomActive);
}
