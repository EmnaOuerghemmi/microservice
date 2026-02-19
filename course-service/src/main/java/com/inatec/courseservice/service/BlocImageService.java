package com.inatec.courseservice.service;

import com.inatec.courseservice.dto.BlocImageCreateDto;
import com.inatec.courseservice.dto.BlocImageDto;

import java.util.List;

public interface BlocImageService {
    List<BlocImageDto> getAllBlocs();
    BlocImageDto getBlocById(Long id);
    BlocImageDto getBlocByElement(Long elementId);
    BlocImageDto createBloc(BlocImageCreateDto createDto);
    BlocImageDto updateBloc(Long id, BlocImageCreateDto updateDto);
    void deleteBloc(Long id);
}
