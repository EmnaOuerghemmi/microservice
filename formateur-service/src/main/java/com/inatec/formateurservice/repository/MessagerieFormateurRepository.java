package com.inatec.formateurservice.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import com.inatec.formateurservice.entity.MessagerieFormateur;
import java.util.List;

@Repository
public interface MessagerieFormateurRepository extends JpaRepository<MessagerieFormateur, Long> {
    List<MessagerieFormateur> findByFormateurId(Long formateurId);
    List<MessagerieFormateur> findByDestinataireId(Long destinataireId);
    List<MessagerieFormateur> findByDestinataireIdAndLu(Long destinataireId, Boolean lu);
    List<MessagerieFormateur> findByPriorite(String priorite);
    List<MessagerieFormateur> findByArchive(Boolean archive);
    List<MessagerieFormateur> findByMessageParentId(Long messageParentId);
}
