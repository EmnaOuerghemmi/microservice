package com.inatec.formateurservice.service;

import com.inatec.formateurservice.dto.SuiviApprenantCreateDto;
import com.inatec.formateurservice.dto.SuiviApprenantDto;
import java.util.List;

public interface SuiviApprenantService {
    List<SuiviApprenantDto> getAllSuivis();
    SuiviApprenantDto getSuiviById(Long id);
    List<SuiviApprenantDto> getSuivisByFormateur(Long formateurId);
    List<SuiviApprenantDto> getSuivisByApprenant(Long apprenantId);
    List<SuiviApprenantDto> getSuivisByStatut(String statut);
    List<SuiviApprenantDto> getSuivisByType(String typeEntretien);
    List<SuiviApprenantDto> getSuivisByNiveau(String niveauProgression);
    SuiviApprenantDto createSuivi(SuiviApprenantCreateDto createDto);
    SuiviApprenantDto updateSuivi(Long id, SuiviApprenantCreateDto updateDto);
    void deleteSuivi(Long id);
    SuiviApprenantDto programmerProchainSuivi(Long id, int joursInterval);
}
