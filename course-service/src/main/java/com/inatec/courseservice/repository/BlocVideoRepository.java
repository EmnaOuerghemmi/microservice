package com.inatec.courseservice.repository;

import com.inatec.courseservice.entity.BlocVideo;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface BlocVideoRepository extends JpaRepository<BlocVideo, Long> {

    Optional<BlocVideo> findByElementId(Long elementId);

    List<BlocVideo> findByPlateforme(String plateforme);

    List<BlocVideo> findByAutoPlay(Boolean autoPlay);
}
