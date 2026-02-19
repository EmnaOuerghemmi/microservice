package com.inatec.courseservice.repository;

import com.inatec.courseservice.entity.BlocCode;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface BlocCodeRepository extends JpaRepository<BlocCode, Long> {

    Optional<BlocCode> findByElementId(Long elementId);

    List<BlocCode> findByLangage(String langage);

    List<BlocCode> findByExecutable(Boolean executable);
}
