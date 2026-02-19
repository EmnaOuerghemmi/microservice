package com.inatec.courseservice.service;

import com.inatec.courseservice.dto.ModuleCoursCreateDto;
import com.inatec.courseservice.dto.ModuleCoursDto;

import java.util.List;

public interface ModuleCoursService {
    List<ModuleCoursDto> getAllModules();
    ModuleCoursDto getModuleById(Long id);
    List<ModuleCoursDto> getModulesByCours(Long coursId);
    ModuleCoursDto createModule(ModuleCoursCreateDto createDto);
    ModuleCoursDto updateModule(Long id, ModuleCoursCreateDto updateDto);
    void deleteModule(Long id);
    void reorganiserModules(Long coursId, List<Long> nouvelOrdre);
}
