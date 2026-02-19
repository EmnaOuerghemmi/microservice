package com.inatec.courseservice.service;

import com.inatec.courseservice.dto.BlocTexteCreateDto;
import com.inatec.courseservice.dto.BlocTexteDto;

import java.util.List;

public interface BlocTexteService {
    List<BlocTexteDto> getAllBlocs();
    BlocTexteDto getBlocById(Long id);
    BlocTexteDto getBlocByElement(Long elementId);
    BlocTexteDto createBloc(BlocTexteCreateDto createDto);
    BlocTexteDto updateBloc(Long id, BlocTexteCreateDto updateDto);
    void deleteBloc(Long id);
}
