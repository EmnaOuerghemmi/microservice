package com.inatec.courseservice.service;

import com.inatec.courseservice.dto.BlocListeCreateDto;
import com.inatec.courseservice.dto.BlocListeDto;

import java.util.List;

public interface BlocListeService {
    List<BlocListeDto> getAllBlocs();
    BlocListeDto getBlocById(Long id);
    BlocListeDto getBlocByElement(Long elementId);
    List<BlocListeDto> getBlocsByType(String type);
    BlocListeDto createBloc(BlocListeCreateDto createDto);
    BlocListeDto updateBloc(Long id, BlocListeCreateDto updateDto);
    void deleteBloc(Long id);
}
