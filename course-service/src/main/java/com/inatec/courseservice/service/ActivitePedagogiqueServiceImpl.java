package com.inatec.courseservice.service;

import com.inatec.courseservice.dto.ActivitePedagogiqueCreateDto;
import com.inatec.courseservice.dto.ActivitePedagogiqueDto;
import com.inatec.courseservice.entity.ActivitePedagogique;
import com.inatec.courseservice.entity.ModuleCours;
import com.inatec.courseservice.mapper.ActivitePedagogiqueMapper;
import com.inatec.courseservice.repository.ActivitePedagogiqueRepository;
import com.inatec.courseservice.repository.ModuleCoursRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class ActivitePedagogiqueServiceImpl implements ActivitePedagogiqueService {

    private final ActivitePedagogiqueRepository activiteRepository;
    private final ModuleCoursRepository moduleRepository;
    private final ActivitePedagogiqueMapper activiteMapper;

    public ActivitePedagogiqueServiceImpl(ActivitePedagogiqueRepository activiteRepository,
                                         ModuleCoursRepository moduleRepository,
                                         ActivitePedagogiqueMapper activiteMapper) {
        this.activiteRepository = activiteRepository;
        this.moduleRepository = moduleRepository;
        this.activiteMapper = activiteMapper;
    }

    @Override
    public List<ActivitePedagogiqueDto> getAllActivites() {
        return activiteRepository.findAll().stream()
                .map(activiteMapper::toDto)
                .collect(Collectors.toList());
    }

    @Override
    public ActivitePedagogiqueDto getActiviteById(Long id) {
        ActivitePedagogique activite = activiteRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Activité non trouvée avec l'id: " + id));
        return activiteMapper.toDto(activite);
    }

    @Override
    public List<ActivitePedagogiqueDto> getActivitesByModule(Long moduleId) {
        return activiteRepository.findByModuleIdOrderByOrdreAsc(moduleId).stream()
                .map(activiteMapper::toDto)
                .collect(Collectors.toList());
    }

    @Override
    public List<ActivitePedagogiqueDto> getActivitesByType(String type) {
        return activiteRepository.findByType(type).stream()
                .map(activiteMapper::toDto)
                .collect(Collectors.toList());
    }

    @Override
    public List<ActivitePedagogiqueDto> getActivitesByDifficulte(String difficulte) {
        return activiteRepository.findByDifficulte(difficulte).stream()
                .map(activiteMapper::toDto)
                .collect(Collectors.toList());
    }

    @Override
    public ActivitePedagogiqueDto createActivite(ActivitePedagogiqueCreateDto createDto) {
        ActivitePedagogique activite = new ActivitePedagogique();
        activite.setType(createDto.getType());
        activite.setTitre(createDto.getTitre());
        activite.setInstructions(createDto.getInstructions());
        activite.setDureeEstimee(createDto.getDureeEstimee());
        activite.setContenuInteractif(createDto.getContenuInteractif());
        activite.setDifficulte(createDto.getDifficulte());
        activite.setOrdre(createDto.getOrdre());

        if (createDto.getModuleId() != null) {
            ModuleCours module = moduleRepository.findById(createDto.getModuleId())
                    .orElseThrow(() -> new RuntimeException("Module non trouvé"));
            activite.setModule(module);
        }

        ActivitePedagogique saved = activiteRepository.save(activite);
        return activiteMapper.toDto(saved);
    }

    @Override
    public ActivitePedagogiqueDto updateActivite(Long id, ActivitePedagogiqueCreateDto updateDto) {
        ActivitePedagogique activite = activiteRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Activité non trouvée avec l'id: " + id));

        activite.setType(updateDto.getType());
        activite.setTitre(updateDto.getTitre());
        activite.setInstructions(updateDto.getInstructions());
        activite.setDureeEstimee(updateDto.getDureeEstimee());
        activite.setContenuInteractif(updateDto.getContenuInteractif());
        activite.setDifficulte(updateDto.getDifficulte());
        activite.setOrdre(updateDto.getOrdre());

        if (updateDto.getModuleId() != null) {
            ModuleCours module = moduleRepository.findById(updateDto.getModuleId())
                    .orElseThrow(() -> new RuntimeException("Module non trouvé"));
            activite.setModule(module);
        }

        ActivitePedagogique updated = activiteRepository.save(activite);
        return activiteMapper.toDto(updated);
    }

    @Override
    public void deleteActivite(Long id) {
        activiteRepository.deleteById(id);
    }
}
