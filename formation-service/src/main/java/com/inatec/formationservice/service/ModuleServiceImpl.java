package com.inatec.formationservice.service;

import com.inatec.formationservice.dto.ModuleCreateDto;
import com.inatec.formationservice.dto.ModuleDto;
import com.inatec.formationservice.entity.Formation;
import com.inatec.formationservice.entity.Module;
import com.inatec.formationservice.mapper.ModuleMapper;
import com.inatec.formationservice.repository.FormationRepository;
import com.inatec.formationservice.repository.ModuleRepository;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class ModuleServiceImpl implements ModuleService {
    private final ModuleRepository moduleRepository;
    private final FormationRepository formationRepository;
    private final ModuleMapper moduleMapper;
    public ModuleServiceImpl(ModuleRepository moduleRepository, FormationRepository formationRepository, ModuleMapper moduleMapper) {
        this.moduleRepository = moduleRepository;
        this.formationRepository = formationRepository;
        this.moduleMapper = moduleMapper;
    }
    @Override
    public List<ModuleDto> getAllModules() {
        return moduleRepository.findAll().stream().map(moduleMapper::toDto).collect(Collectors.toList());
    }
    @Override
    public ModuleDto getModuleById(Long id) {
        return moduleMapper.toDto(moduleRepository.findById(id).orElseThrow(() -> new RuntimeException("Module non trouvé")));
    }
    @Override
    public List<ModuleDto> getModulesByFormation(Long formationId) {
        return moduleRepository.findByFormationIdOrderByOrdreAffichageAsc(formationId).stream().map(moduleMapper::toDto).collect(Collectors.toList());
    }
    @Override
    public ModuleDto createModule(ModuleCreateDto dto) {
        Module m = new Module();
        m.setTitre(dto.getTitre());
        m.setDescription(dto.getDescription());
        m.setDuree(dto.getDuree());
        m.setOrdreAffichage(dto.getOrdreAffichage());
        m.setObjectifs(dto.getObjectifs());
        if (dto.getFormationId() != null) {
            Formation f = formationRepository.findById(dto.getFormationId()).orElseThrow(() -> new RuntimeException("Formation non trouvée"));
            m.setFormation(f);
        }
        return moduleMapper.toDto(moduleRepository.save(m));
    }
    @Override
    public ModuleDto updateModule(Long id, ModuleCreateDto dto) {
        Module m = moduleRepository.findById(id).orElseThrow(() -> new RuntimeException("Module non trouvé"));
        m.setTitre(dto.getTitre());
        m.setDescription(dto.getDescription());
        m.setDuree(dto.getDuree());
        m.setOrdreAffichage(dto.getOrdreAffichage());
        m.setObjectifs(dto.getObjectifs());
        if (dto.getFormationId() != null) {
            Formation f = formationRepository.findById(dto.getFormationId()).orElseThrow(() -> new RuntimeException("Formation non trouvée"));
            m.setFormation(f);
        }
        return moduleMapper.toDto(moduleRepository.save(m));
    }
    @Override
    public void deleteModule(Long id) { moduleRepository.deleteById(id); }
}
