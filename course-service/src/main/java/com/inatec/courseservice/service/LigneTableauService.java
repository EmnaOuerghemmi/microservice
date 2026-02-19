package com.inatec.courseservice.service;

import com.inatec.courseservice.dto.LigneTableauCreateDto;
import com.inatec.courseservice.dto.LigneTableauDto;

import java.util.List;

public interface LigneTableauService {
    List<LigneTableauDto> getAllLignes();
    LigneTableauDto getLigneById(Long id);
    List<LigneTableauDto> getLignesByTableau(Long tableauId);
    List<LigneTableauDto> getLignesEpinglees(Long tableauId);
    LigneTableauDto createLigne(LigneTableauCreateDto createDto);
    LigneTableauDto updateLigne(Long id, LigneTableauCreateDto updateDto);
    void deleteLigne(Long id);
    LigneTableauDto basculerEpinglage(Long id);
}
