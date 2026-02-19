package com.inatec.formateurservice.service;

import com.inatec.formateurservice.dto.DisponibiliteFormateurCreateDto;
import com.inatec.formateurservice.dto.DisponibiliteFormateurDto;
import java.time.LocalTime;
import java.util.List;

public interface DisponibiliteFormateurService {
    List<DisponibiliteFormateurDto> getAllDisponibilites();
    DisponibiliteFormateurDto getDisponibiliteById(Long id);
    List<DisponibiliteFormateurDto> getDisponibilitesByFormateur(Long formateurId);
    List<DisponibiliteFormateurDto> getDisponibilitesByJour(String jourSemaine);
    DisponibiliteFormateurDto createDisponibilite(DisponibiliteFormateurCreateDto createDto);
    DisponibiliteFormateurDto updateDisponibilite(Long id, DisponibiliteFormateurCreateDto updateDto);
    void deleteDisponibilite(Long id);
    boolean verifierDisponibilite(Long formateurId, String jourSemaine, LocalTime heure);
}
