package com.inatec.formationservice.service;
import com.inatec.formationservice.dto.FormationCreateDto;
import com.inatec.formationservice.dto.FormationDto;
import java.util.List;
public interface FormationService {
    List<FormationDto> getAllFormations();
    FormationDto getFormationById(Long id);
    List<FormationDto> getFormationsByFormateur(Long formateurId);
    List<FormationDto> getFormationsByNiveau(String niveau);
    FormationDto createFormation(FormationCreateDto createDto);
    FormationDto updateFormation(Long id, FormationCreateDto updateDto);
    void deleteFormation(Long id);
}
