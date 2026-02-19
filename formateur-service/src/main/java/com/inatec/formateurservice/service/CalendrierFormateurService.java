package com.inatec.formateurservice.service;

import com.inatec.formateurservice.dto.CalendrierFormateurCreateDto;
import com.inatec.formateurservice.dto.CalendrierFormateurDto;
import java.util.List;

public interface CalendrierFormateurService {
    List<CalendrierFormateurDto> getAllCalendriers();
    CalendrierFormateurDto getCalendrierById(Long id);
    List<CalendrierFormateurDto> getCalendriersByFormateur(Long formateurId);
    List<CalendrierFormateurDto> getCalendriersByType(String type);
    List<CalendrierFormateurDto> getCalendriersPartages();
    CalendrierFormateurDto createCalendrier(CalendrierFormateurCreateDto createDto);
    CalendrierFormateurDto updateCalendrier(Long id, CalendrierFormateurCreateDto updateDto);
    void deleteCalendrier(Long id);
}
