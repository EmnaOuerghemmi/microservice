package com.inatec.formationservice.service;
import com.inatec.formationservice.dto.ModuleCreateDto;
import com.inatec.formationservice.dto.ModuleDto;
import java.util.List;
public interface ModuleService {
    List<ModuleDto> getAllModules();
    ModuleDto getModuleById(Long id);
    List<ModuleDto> getModulesByFormation(Long formationId);
    ModuleDto createModule(ModuleCreateDto createDto);
    ModuleDto updateModule(Long id, ModuleCreateDto updateDto);
    void deleteModule(Long id);
}
