package com.inatec.formateurservice.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import com.inatec.formateurservice.entity.Formateur;
import java.util.List;
import java.util.Optional;

@Repository
public interface FormateurRepository extends JpaRepository<Formateur, Long> {
    Optional<Formateur> findByUtilisateurId(Long utilisateurId);
    List<Formateur> findBySpecialite(String specialite);
    List<Formateur> findByNiveauExpertise(String niveauExpertise);
    List<Formateur> findByStatut(String statut);
    List<Formateur> findByTypeContrat(String typeContrat);
}
