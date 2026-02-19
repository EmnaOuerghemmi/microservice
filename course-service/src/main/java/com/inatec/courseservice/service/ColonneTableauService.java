package com.inatec.courseservice.service;

import com.inatec.courseservice.dto.ColonneTableauCreateDto;
import com.inatec.courseservice.dto.ColonneTableauDto;

import java.util.List;

public interface ColonneTableauService {
    List<ColonneTableauDto> getAllColonnes();
    ColonneTableauDto getColonneById(Long id);
    List<ColonneTableauDto> getColonnesByTableau(Long tableauId);
    List<ColonneTableauDto> getColonnesByType(String type);
    ColonneTableauDto createColonne(ColonneTableauCreateDto createDto);
    ColonneTableauDto updateColonne(Long id, ColonneTableauCreateDto updateDto);
    void deleteColonne(Long id);
    Boolean validerValeurColonne(Long colonneId, String valeur);
}
