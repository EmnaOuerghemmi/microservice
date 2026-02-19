package com.inatec.formateurservice.service;

import com.inatec.formateurservice.dto.FormateurCreateDto;
import com.inatec.formateurservice.dto.FormateurDto;
import java.util.List;

public interface FormateurService {
    List<FormateurDto> getAllFormateurs();
    FormateurDto getFormateurById(Long id);
    FormateurDto getFormateurByUtilisateurId(Long utilisateurId);
    List<FormateurDto> getFormateursBySpecialite(String specialite);
    List<FormateurDto> getFormateursByNiveauExpertise(String niveauExpertise);
    List<FormateurDto> getFormateursByStatut(String statut);
    FormateurDto createFormateur(FormateurCreateDto createDto);
    FormateurDto updateFormateur(Long id, FormateurCreateDto updateDto);
    void deleteFormateur(Long id);
    Float calculerCoutSession(Long formateurId, Integer heures);
}
