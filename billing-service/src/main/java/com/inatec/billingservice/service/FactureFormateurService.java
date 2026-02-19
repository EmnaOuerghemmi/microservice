package com.inatec.billingservice.service;

import com.inatec.billingservice.dto.FactureFormateurCreateDto;
import com.inatec.billingservice.dto.FactureFormateurDto;

import java.util.List;

public interface FactureFormateurService {
    List<FactureFormateurDto> getAllFactures();
    FactureFormateurDto getFactureById(Long id);
    List<FactureFormateurDto> getFacturesByFormateur(Long formateurId);
    List<FactureFormateurDto> getFacturesByStatut(String statut);
    FactureFormateurDto getFactureByNumero(String numeroFacture);
    FactureFormateurDto createFacture(FactureFormateurCreateDto createDto);
    FactureFormateurDto updateFacture(Long id, FactureFormateurCreateDto updateDto);
    void deleteFacture(Long id);
    FactureFormateurDto calculerTotalFacture(Long id);
    FactureFormateurDto changerStatut(Long id, String nouveauStatut);
}
