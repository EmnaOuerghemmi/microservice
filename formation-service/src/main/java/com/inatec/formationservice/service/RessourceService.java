package com.inatec.formationservice.service;
import com.inatec.formationservice.dto.RessourceCreateDto;
import com.inatec.formationservice.dto.RessourceDto;
import java.util.List;
public interface RessourceService {
    List<RessourceDto> getAllRessources();
    RessourceDto getRessourceById(Long id);
    List<RessourceDto> getRessourcesByModule(Long moduleId);
    List<RessourceDto> getRessourcesByAuteur(Long auteurId);
    List<RessourceDto> getRessourcesByType(String type);
    RessourceDto createRessource(RessourceCreateDto createDto);
    RessourceDto updateRessource(Long id, RessourceCreateDto updateDto);
    void deleteRessource(Long id);
}
