package com.inatec.billingservice.service;

import com.inatec.billingservice.dto.LigneFactureCreateDto;
import com.inatec.billingservice.dto.LigneFactureDto;

import java.util.List;

public interface LigneFactureService {
    List<LigneFactureDto> getAllLignes();
    LigneFactureDto getLigneById(Long id);
    List<LigneFactureDto> getLignesByFacture(Long factureId);
    List<LigneFactureDto> getLignesByType(String typePrestation);
    LigneFactureDto createLigne(LigneFactureCreateDto createDto);
    LigneFactureDto updateLigne(Long id, LigneFactureCreateDto updateDto);
    void deleteLigne(Long id);
}
