package com.inatec.courseservice.service;

import com.inatec.courseservice.dto.BlocVideoCreateDto;
import com.inatec.courseservice.dto.BlocVideoDto;

import java.util.List;

public interface BlocVideoService {
    List<BlocVideoDto> getAllBlocs();
    BlocVideoDto getBlocById(Long id);
    BlocVideoDto getBlocByElement(Long elementId);
    BlocVideoDto createBloc(BlocVideoCreateDto createDto);
    BlocVideoDto updateBloc(Long id, BlocVideoCreateDto updateDto);
    void deleteBloc(Long id);
}
