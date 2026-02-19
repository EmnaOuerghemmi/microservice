package com.inatec.formationservice.service;

import com.inatec.formationservice.dto.FormationCreateDto;
import com.inatec.formationservice.dto.FormationDto;
import com.inatec.formationservice.entity.Formation;
import com.inatec.formationservice.mapper.FormationMapper;
import com.inatec.formationservice.repository.FormationRepository;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class FormationServiceImpl implements FormationService {
    private final FormationRepository formationRepository;
    private final FormationMapper formationMapper;
    public FormationServiceImpl(FormationRepository formationRepository, FormationMapper formationMapper) {
        this.formationRepository = formationRepository;
        this.formationMapper = formationMapper;
    }
    @Override
    public List<FormationDto> getAllFormations() {
        return formationRepository.findAll().stream().map(formationMapper::toDto).collect(Collectors.toList());
    }
    @Override
    public FormationDto getFormationById(Long id) {
        return formationMapper.toDto(formationRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Formation non trouvée avec l'id: " + id)));
    }
    @Override
    public List<FormationDto> getFormationsByFormateur(Long formateurId) {
        return formationRepository.findByFormateurId(formateurId).stream().map(formationMapper::toDto).collect(Collectors.toList());
    }
    @Override
    public List<FormationDto> getFormationsByNiveau(String niveau) {
        return formationRepository.findByNiveau(niveau).stream().map(formationMapper::toDto).collect(Collectors.toList());
    }
    @Override
    public FormationDto createFormation(FormationCreateDto createDto) {
        Formation f = new Formation();
        f.setTitre(createDto.getTitre());
        f.setDescription(createDto.getDescription());
        f.setDuree(createDto.getDuree());
        f.setNiveau(createDto.getNiveau());
        f.setPrix(createDto.getPrix());
        f.setNombrePlaces(createDto.getNombrePlaces());
        f.setFormateurId(createDto.getFormateurId());
        return formationMapper.toDto(formationRepository.save(f));
    }
    @Override
    public FormationDto updateFormation(Long id, FormationCreateDto updateDto) {
        Formation f = formationRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Formation non trouvée avec l'id: " + id));
        f.setTitre(updateDto.getTitre());
        f.setDescription(updateDto.getDescription());
        f.setDuree(updateDto.getDuree());
        f.setNiveau(updateDto.getNiveau());
        f.setPrix(updateDto.getPrix());
        f.setNombrePlaces(updateDto.getNombrePlaces());
        f.setFormateurId(updateDto.getFormateurId());
        return formationMapper.toDto(formationRepository.save(f));
    }
    @Override
    public void deleteFormation(Long id) { formationRepository.deleteById(id); }
}
