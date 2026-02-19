package com.inatec.courseservice.service;

import com.inatec.courseservice.dto.BlocCodeCreateDto;
import com.inatec.courseservice.dto.BlocCodeDto;

import java.util.List;

public interface BlocCodeService {
    List<BlocCodeDto> getAllBlocs();
    BlocCodeDto getBlocById(Long id);
    BlocCodeDto getBlocByElement(Long elementId);
    List<BlocCodeDto> getBlocsByLangage(String langage);
    BlocCodeDto createBloc(BlocCodeCreateDto createDto);
    BlocCodeDto updateBloc(Long id, BlocCodeCreateDto updateDto);
    void deleteBloc(Long id);
}
