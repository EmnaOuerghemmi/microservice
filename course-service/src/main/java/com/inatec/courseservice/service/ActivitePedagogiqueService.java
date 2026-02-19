package com.inatec.courseservice.service;

import com.inatec.courseservice.dto.ActivitePedagogiqueCreateDto;
import com.inatec.courseservice.dto.ActivitePedagogiqueDto;

import java.util.List;

public interface ActivitePedagogiqueService {
    List<ActivitePedagogiqueDto> getAllActivites();
    ActivitePedagogiqueDto getActiviteById(Long id);
    List<ActivitePedagogiqueDto> getActivitesByModule(Long moduleId);
    List<ActivitePedagogiqueDto> getActivitesByType(String type);
    List<ActivitePedagogiqueDto> getActivitesByDifficulte(String difficulte);
    ActivitePedagogiqueDto createActivite(ActivitePedagogiqueCreateDto createDto);
    ActivitePedagogiqueDto updateActivite(Long id, ActivitePedagogiqueCreateDto updateDto);
    void deleteActivite(Long id);
}
