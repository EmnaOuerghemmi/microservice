package com.inatec.courseservice.repository;

import com.inatec.courseservice.entity.QuestionQuiz;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface QuestionQuizRepository extends JpaRepository<QuestionQuiz, Long> {

    List<QuestionQuiz> findByQuizId(Long quizId);

    List<QuestionQuiz> findByQuizIdOrderByOrdreAsc(Long quizId);

    List<QuestionQuiz> findByType(String type);

    List<QuestionQuiz> findByDifficulte(String difficulte);
}
