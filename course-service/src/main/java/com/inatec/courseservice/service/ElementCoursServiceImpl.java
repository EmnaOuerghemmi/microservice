package com.inatec.courseservice.service;

import com.inatec.courseservice.dto.ElementCoursCreateDto;
import com.inatec.courseservice.dto.ElementCoursDto;
import com.inatec.courseservice.entity.ElementCours;
import com.inatec.courseservice.entity.ModuleCours;
import com.inatec.courseservice.mapper.ElementCoursMapper;
import com.inatec.courseservice.repository.ElementCoursRepository;
import com.inatec.courseservice.repository.ModuleCoursRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class ElementCoursServiceImpl implements ElementCoursService {

    private final ElementCoursRepository elementRepository;
    private final ModuleCoursRepository moduleRepository;
    private final ElementCoursMapper elementMapper;

    public ElementCoursServiceImpl(ElementCoursRepository elementRepository,
                                  ModuleCoursRepository moduleRepository,
                                  ElementCoursMapper elementMapper) {
        this.elementRepository = elementRepository;
        this.moduleRepository = moduleRepository;
        this.elementMapper = elementMapper;
    }

    @Override
    public List<ElementCoursDto> getAllElements() {
        return elementRepository.findAll().stream()
                .map(elementMapper::toDto)
                .collect(Collectors.toList());
    }

    @Override
    public ElementCoursDto getElementById(Long id) {
        ElementCours element = elementRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Élément non trouvé avec l'id: " + id));
        return elementMapper.toDto(element);
    }

    @Override
    public List<ElementCoursDto> getElementsByModule(Long moduleId) {
        return elementRepository.findByModuleIdOrderByOrdreAsc(moduleId).stream()
                .map(elementMapper::toDto)
                .collect(Collectors.toList());
    }

    @Override
    public List<ElementCoursDto> getElementsVisibles(Long moduleId) {
        return elementRepository.findByModuleIdAndVisible(moduleId, true).stream()
                .map(elementMapper::toDto)
                .collect(Collectors.toList());
    }

    @Override
    public ElementCoursDto createElement(ElementCoursCreateDto createDto) {
        ElementCours element = new ElementCours();
        element.setType(createDto.getType());
        element.setOrdre(createDto.getOrdre());
        element.setContenu(createDto.getContenu());
        element.setStyle(createDto.getStyle());
        element.setConfig(createDto.getConfig());
        element.setVisible(createDto.getVisible());
        element.setAlignement(createDto.getAlignement());
        element.setLargeur(createDto.getLargeur());
        element.setHauteur(createDto.getHauteur());
        element.setAnimation(createDto.getAnimation());

        if (createDto.getModuleId() != null) {
            ModuleCours module = moduleRepository.findById(createDto.getModuleId())
                    .orElseThrow(() -> new RuntimeException("Module non trouvé"));
            element.setModule(module);
        }

        ElementCours saved = elementRepository.save(element);
        return elementMapper.toDto(saved);
    }

    @Override
    public ElementCoursDto updateElement(Long id, ElementCoursCreateDto updateDto) {
        ElementCours element = elementRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Élément non trouvé avec l'id: " + id));

        element.setType(updateDto.getType());
        element.setOrdre(updateDto.getOrdre());
        element.setContenu(updateDto.getContenu());
        element.setStyle(updateDto.getStyle());
        element.setConfig(updateDto.getConfig());
        element.setVisible(updateDto.getVisible());
        element.setAlignement(updateDto.getAlignement());
        element.setLargeur(updateDto.getLargeur());
        element.setHauteur(updateDto.getHauteur());
        element.setAnimation(updateDto.getAnimation());

        ElementCours updated = elementRepository.save(element);
        return elementMapper.toDto(updated);
    }

    @Override
    public void deleteElement(Long id) {
        elementRepository.deleteById(id);
    }

    @Override
    public ElementCoursDto dupliquerElement(Long id) {
        ElementCours element = elementRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Élément non trouvé avec l'id: " + id));
        ElementCours copie = element.dupliquer();
        ElementCours saved = elementRepository.save(copie);
        return elementMapper.toDto(saved);
    }
}
