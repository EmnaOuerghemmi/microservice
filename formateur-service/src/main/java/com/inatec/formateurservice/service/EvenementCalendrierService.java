package com.inatec.formateurservice.service;

import com.inatec.formateurservice.dto.EvenementCalendrierCreateDto;
import com.inatec.formateurservice.dto.EvenementCalendrierDto;
import java.time.LocalDateTime;
import java.util.List;

public interface EvenementCalendrierService {
    List<EvenementCalendrierDto> getAllEvenements();
    EvenementCalendrierDto getEvenementById(Long id);
    List<EvenementCalendrierDto> getEvenementsByCalendrier(Long calendrierId);
    List<EvenementCalendrierDto> getEvenementsByType(String type);
    List<EvenementCalendrierDto> getEvenementsByStatut(String statut);
    List<EvenementCalendrierDto> getEvenementsByPeriode(LocalDateTime debut, LocalDateTime fin);
    EvenementCalendrierDto createEvenement(EvenementCalendrierCreateDto createDto);
    EvenementCalendrierDto updateEvenement(Long id, EvenementCalendrierCreateDto updateDto);
    void deleteEvenement(Long id);
}
