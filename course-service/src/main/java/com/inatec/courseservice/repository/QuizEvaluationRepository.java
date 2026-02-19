package com.inatec.courseservice.repository;

import com.inatec.courseservice.entity.QuizEvaluation;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface QuizEvaluationRepository extends JpaRepository<QuizEvaluation, Long> {

    List<QuizEvaluation> findByActiviteId(Long activiteId);

    List<QuizEvaluation> findByNotation(String notation);
}
