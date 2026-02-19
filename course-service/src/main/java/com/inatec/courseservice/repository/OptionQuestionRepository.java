package com.inatec.courseservice.repository;

import com.inatec.courseservice.entity.OptionQuestion;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface OptionQuestionRepository extends JpaRepository<OptionQuestion, Long> {

    List<OptionQuestion> findByQuestionId(Long questionId);

    List<OptionQuestion> findByQuestionIdOrderByOrdreAsc(Long questionId);

    List<OptionQuestion> findByQuestionIdAndCorrecte(Long questionId, Boolean correcte);
}
