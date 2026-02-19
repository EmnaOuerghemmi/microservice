package com.inatec.courseservice.service;

import com.inatec.courseservice.dto.BlocFichierCreateDto;
import com.inatec.courseservice.dto.BlocFichierDto;

import java.util.List;

public interface BlocFichierService {
    List<BlocFichierDto> getAllBlocs();
    BlocFichierDto getBlocById(Long id);
    BlocFichierDto getBlocByElement(Long elementId);
    BlocFichierDto createBloc(BlocFichierCreateDto createDto);
    BlocFichierDto updateBloc(Long id, BlocFichierCreateDto updateDto);
    void deleteBloc(Long id);
    BlocFichierDto incrementerTelechargement(Long id);
}
