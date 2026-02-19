package com.inatec.courseservice.service;

import com.inatec.courseservice.dto.SupportCoursCreateDto;
import com.inatec.courseservice.dto.SupportCoursDto;

import java.util.List;

public interface SupportCoursService {
    List<SupportCoursDto> getAllSupports();
    SupportCoursDto getSupportById(Long id);
    List<SupportCoursDto> getSupportsByCours(Long coursId);
    List<SupportCoursDto> getSupportsByType(String typeSupport);
    List<SupportCoursDto> getSupportsInteractifs();
    SupportCoursDto createSupport(SupportCoursCreateDto createDto);
    SupportCoursDto updateSupport(Long id, SupportCoursCreateDto updateDto);
    void deleteSupport(Long id);
}
