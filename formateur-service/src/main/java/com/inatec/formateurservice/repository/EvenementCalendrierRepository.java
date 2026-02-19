package com.inatec.formateurservice.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import com.inatec.formateurservice.entity.EvenementCalendrier;
import java.time.LocalDateTime;
import java.util.List;

@Repository
public interface EvenementCalendrierRepository extends JpaRepository<EvenementCalendrier, Long> {
    List<EvenementCalendrier> findByCalendrierId(Long calendrierId);
    List<EvenementCalendrier> findByType(String type);
    List<EvenementCalendrier> findByStatut(String statut);
    List<EvenementCalendrier> findByDateDebutBetween(LocalDateTime debut, LocalDateTime fin);
    List<EvenementCalendrier> findByRecurrent(Boolean recurrent);
}
