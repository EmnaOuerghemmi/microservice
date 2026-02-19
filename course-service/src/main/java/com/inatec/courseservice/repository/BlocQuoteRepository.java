package com.inatec.courseservice.repository;

import com.inatec.courseservice.entity.BlocQuote;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface BlocQuoteRepository extends JpaRepository<BlocQuote, Long> {

    Optional<BlocQuote> findByElementId(Long elementId);

    List<BlocQuote> findByAuteur(String auteur);

    List<BlocQuote> findByStyle(String style);
}
