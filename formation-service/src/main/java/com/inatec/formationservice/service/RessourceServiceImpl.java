package com.inatec.formationservice.service;

import com.inatec.formationservice.dto.RessourceCreateDto;
import com.inatec.formationservice.dto.RessourceDto;
import com.inatec.formationservice.entity.Module;
import com.inatec.formationservice.entity.Ressource;
import com.inatec.formationservice.mapper.RessourceMapper;
import com.inatec.formationservice.repository.ModuleRepository;
import com.inatec.formationservice.repository.RessourceRepository;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class RessourceServiceImpl implements RessourceService {
    private final RessourceRepository ressourceRepository;
    private final ModuleRepository moduleRepository;
    private final RessourceMapper ressourceMapper;
    public RessourceServiceImpl(RessourceRepository ressourceRepository, ModuleRepository moduleRepository, RessourceMapper ressourceMapper) {
        this.ressourceRepository = ressourceRepository;
        this.moduleRepository = moduleRepository;
        this.ressourceMapper = ressourceMapper;
    }
    @Override
    public List<RessourceDto> getAllRessources() {
        return ressourceRepository.findAll().stream().map(ressourceMapper::toDto).collect(Collectors.toList());
    }
    @Override
    public RessourceDto getRessourceById(Long id) {
        return ressourceMapper.toDto(ressourceRepository.findById(id).orElseThrow(() -> new RuntimeException("Ressource non trouvée")));
    }
    @Override
    public List<RessourceDto> getRessourcesByModule(Long moduleId) {
        return ressourceRepository.findByModuleId(moduleId).stream().map(ressourceMapper::toDto).collect(Collectors.toList());
    }
    @Override
    public List<RessourceDto> getRessourcesByAuteur(Long auteurId) {
        return ressourceRepository.findByAuteurId(auteurId).stream().map(ressourceMapper::toDto).collect(Collectors.toList());
    }
    @Override
    public List<RessourceDto> getRessourcesByType(String type) {
        return ressourceRepository.findByType(type).stream().map(ressourceMapper::toDto).collect(Collectors.toList());
    }
    @Override
    public RessourceDto createRessource(RessourceCreateDto dto) {
        Ressource r = new Ressource();
        r.setTitre(dto.getTitre());
        r.setDescription(dto.getDescription());
        r.setType(dto.getType());
        r.setUrl(dto.getUrl());
        r.setCheminFichier(dto.getCheminFichier());
        r.setTaille(dto.getTaille());
        r.setAuteurId(dto.getAuteurId());
        if (dto.getModuleId() != null) {
            Module m = moduleRepository.findById(dto.getModuleId()).orElseThrow(() -> new RuntimeException("Module non trouvé"));
            r.setModule(m);
        }
        return ressourceMapper.toDto(ressourceRepository.save(r));
    }
    @Override
    public RessourceDto updateRessource(Long id, RessourceCreateDto dto) {
        Ressource r = ressourceRepository.findById(id).orElseThrow(() -> new RuntimeException("Ressource non trouvée"));
        r.setTitre(dto.getTitre());
        r.setDescription(dto.getDescription());
        r.setType(dto.getType());
        r.setUrl(dto.getUrl());
        r.setCheminFichier(dto.getCheminFichier());
        r.setTaille(dto.getTaille());
        r.setAuteurId(dto.getAuteurId());
        if (dto.getModuleId() != null) {
            Module m = moduleRepository.findById(dto.getModuleId()).orElseThrow(() -> new RuntimeException("Module non trouvé"));
            r.setModule(m);
        }
        return ressourceMapper.toDto(ressourceRepository.save(r));
    }
    @Override
    public void deleteRessource(Long id) { ressourceRepository.deleteById(id); }
}
