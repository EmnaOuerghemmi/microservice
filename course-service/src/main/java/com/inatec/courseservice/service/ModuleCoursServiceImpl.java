package com.inatec.courseservice.service;

import com.inatec.courseservice.dto.ModuleCoursCreateDto;
import com.inatec.courseservice.dto.ModuleCoursDto;
import com.inatec.courseservice.entity.CoursFormateur;
import com.inatec.courseservice.entity.ModuleCours;
import com.inatec.courseservice.mapper.ModuleCoursMapper;
import com.inatec.courseservice.repository.CoursFormateurRepository;
import com.inatec.courseservice.repository.ModuleCoursRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class ModuleCoursServiceImpl implements ModuleCoursService {

    private final ModuleCoursRepository moduleRepository;
    private final CoursFormateurRepository coursRepository;
    private final ModuleCoursMapper moduleMapper;

    public ModuleCoursServiceImpl(ModuleCoursRepository moduleRepository,
                                 CoursFormateurRepository coursRepository,
                                 ModuleCoursMapper moduleMapper) {
        this.moduleRepository = moduleRepository;
        this.coursRepository = coursRepository;
        this.moduleMapper = moduleMapper;
    }

    @Override
    public List<ModuleCoursDto> getAllModules() {
        return moduleRepository.findAll().stream()
                .map(moduleMapper::toDto)
                .collect(Collectors.toList());
    }

    @Override
    public ModuleCoursDto getModuleById(Long id) {
        ModuleCours module = moduleRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Module non trouvé avec l'id: " + id));
        return moduleMapper.toDto(module);
    }

    @Override
    public List<ModuleCoursDto> getModulesByCours(Long coursId) {
        return moduleRepository.findByCoursIdOrderByOrdreAsc(coursId).stream()
                .map(moduleMapper::toDto)
                .collect(Collectors.toList());
    }

    @Override
    public ModuleCoursDto createModule(ModuleCoursCreateDto createDto) {
        ModuleCours module = new ModuleCours();
        module.setTitre(createDto.getTitre());
        module.setDescription(createDto.getDescription());
        module.setOrdre(createDto.getOrdre());
        module.setDureeEstimee(createDto.getDureeEstimee());
        module.setCouleur(createDto.getCouleur());
        module.setIcone(createDto.getIcone());

        if (createDto.getCoursId() != null) {
            CoursFormateur cours = coursRepository.findById(createDto.getCoursId())
                    .orElseThrow(() -> new RuntimeException("Cours non trouvé"));
            module.setCours(cours);
        }

        ModuleCours saved = moduleRepository.save(module);
        return moduleMapper.toDto(saved);
    }

    @Override
    public ModuleCoursDto updateModule(Long id, ModuleCoursCreateDto updateDto) {
        ModuleCours module = moduleRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Module non trouvé avec l'id: " + id));

        module.setTitre(updateDto.getTitre());
        module.setDescription(updateDto.getDescription());
        module.setOrdre(updateDto.getOrdre());
        module.setDureeEstimee(updateDto.getDureeEstimee());
        module.setCouleur(updateDto.getCouleur());
        module.setIcone(updateDto.getIcone());

        if (updateDto.getCoursId() != null) {
            CoursFormateur cours = coursRepository.findById(updateDto.getCoursId())
                    .orElseThrow(() -> new RuntimeException("Cours non trouvé"));
            module.setCours(cours);
        }

        ModuleCours updated = moduleRepository.save(module);
        return moduleMapper.toDto(updated);
    }

    @Override
    public void deleteModule(Long id) {
        moduleRepository.deleteById(id);
    }

    @Override
    public void reorganiserModules(Long coursId, List<Long> nouvelOrdre) {
        for (int i = 0; i < nouvelOrdre.size(); i++) {
            Long moduleId = nouvelOrdre.get(i);
            ModuleCours module = moduleRepository.findById(moduleId)
                    .orElseThrow(() -> new RuntimeException("Module non trouvé: " + moduleId));
            module.setOrdre(i + 1);
            moduleRepository.save(module);
        }
    }
}
