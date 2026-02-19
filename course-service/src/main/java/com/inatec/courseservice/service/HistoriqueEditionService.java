package com.inatec.courseservice.service;

import com.inatec.courseservice.dto.HistoriqueEditionCreateDto;
import com.inatec.courseservice.dto.HistoriqueEditionDto;

import java.util.List;

public interface HistoriqueEditionService {
    List<HistoriqueEditionDto> getAllHistoriques();
    HistoriqueEditionDto getHistoriqueById(Long id);
    List<HistoriqueEditionDto> getHistoriquesByCours(Long coursId);
    List<HistoriqueEditionDto> getHistoriquesByUtilisateur(Long utilisateurId);
    List<HistoriqueEditionDto> getHistoriquesRecents();
    HistoriqueEditionDto createHistorique(HistoriqueEditionCreateDto createDto);
    void deleteHistorique(Long id);
}
