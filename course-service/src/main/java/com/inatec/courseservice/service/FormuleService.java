package com.inatec.courseservice.service;

import com.inatec.courseservice.dto.FormuleCreateDto;
import com.inatec.courseservice.dto.FormuleDto;

import java.util.List;

public interface FormuleService {
    List<FormuleDto> getAllFormules();
    FormuleDto getFormuleById(Long id);
    List<FormuleDto> getFormulesByTableau(Long tableauId);
    FormuleDto getFormuleByCellule(String celluleCible);
    List<FormuleDto> getFormulesActives(Long tableauId);
    FormuleDto createFormule(FormuleCreateDto createDto);
    FormuleDto updateFormule(Long id, FormuleCreateDto updateDto);
    void deleteFormule(Long id);
    Boolean validerFormule(Long id);
}
