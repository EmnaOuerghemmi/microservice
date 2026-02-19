package com.inatec.formateurservice.service;

import org.springframework.stereotype.Service;
import com.inatec.formateurservice.entity.CalendrierFormateur;
import com.inatec.formateurservice.entity.Formateur;
import com.inatec.formateurservice.repository.CalendrierFormateurRepository;
import com.inatec.formateurservice.repository.FormateurRepository;
import com.inatec.formateurservice.dto.CalendrierFormateurCreateDto;
import com.inatec.formateurservice.dto.CalendrierFormateurDto;
import com.inatec.formateurservice.mapper.CalendrierFormateurMapper;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class CalendrierFormateurServiceImpl implements CalendrierFormateurService {

    private final CalendrierFormateurRepository calendrierRepository;
    private final FormateurRepository formateurRepository;
    private final CalendrierFormateurMapper calendrierMapper;

    public CalendrierFormateurServiceImpl(CalendrierFormateurRepository calendrierRepository,
                                         FormateurRepository formateurRepository,
                                         CalendrierFormateurMapper calendrierMapper) {
        this.calendrierRepository = calendrierRepository;
        this.formateurRepository = formateurRepository;
        this.calendrierMapper = calendrierMapper;
    }

    @Override
    public List<CalendrierFormateurDto> getAllCalendriers() {
        return calendrierRepository.findAll().stream()
                .map(calendrierMapper::toDto)
                .collect(Collectors.toList());
    }

    @Override
    public CalendrierFormateurDto getCalendrierById(Long id) {
        CalendrierFormateur calendrier = calendrierRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Calendrier non trouvé avec l'id: " + id));
        return calendrierMapper.toDto(calendrier);
    }

    @Override
    public List<CalendrierFormateurDto> getCalendriersByFormateur(Long formateurId) {
        return calendrierRepository.findByFormateurId(formateurId).stream()
                .map(calendrierMapper::toDto)
                .collect(Collectors.toList());
    }

    @Override
    public List<CalendrierFormateurDto> getCalendriersByType(String type) {
        return calendrierRepository.findByType(type).stream()
                .map(calendrierMapper::toDto)
                .collect(Collectors.toList());
    }

    @Override
    public List<CalendrierFormateurDto> getCalendriersPartages() {
        return calendrierRepository.findByPartage(true).stream()
                .map(calendrierMapper::toDto)
                .collect(Collectors.toList());
    }

    @Override
    public CalendrierFormateurDto createCalendrier(CalendrierFormateurCreateDto createDto) {
        CalendrierFormateur calendrier = new CalendrierFormateur();
        calendrier.setNom(createDto.getNom());
        calendrier.setDescription(createDto.getDescription());
        calendrier.setType(createDto.getType());
        calendrier.setCouleur(createDto.getCouleur());
        calendrier.setPreferences(createDto.getPreferences());
        calendrier.setPartage(createDto.getPartage());
        calendrier.setNotificationsActives(createDto.getNotificationsActives());

        if (createDto.getFormateurId() != null) {
            Formateur formateur = formateurRepository.findById(createDto.getFormateurId())
                    .orElseThrow(() -> new RuntimeException("Formateur non trouvé"));
            calendrier.setFormateur(formateur);
        }

        CalendrierFormateur saved = calendrierRepository.save(calendrier);
        return calendrierMapper.toDto(saved);
    }

    @Override
    public CalendrierFormateurDto updateCalendrier(Long id, CalendrierFormateurCreateDto updateDto) {
        CalendrierFormateur calendrier = calendrierRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Calendrier non trouvé avec l'id: " + id));

        calendrier.setNom(updateDto.getNom());
        calendrier.setDescription(updateDto.getDescription());
        calendrier.setType(updateDto.getType());
        calendrier.setCouleur(updateDto.getCouleur());
        calendrier.setPreferences(updateDto.getPreferences());
        calendrier.setPartage(updateDto.getPartage());
        calendrier.setNotificationsActives(updateDto.getNotificationsActives());

        if (updateDto.getFormateurId() != null) {
            Formateur formateur = formateurRepository.findById(updateDto.getFormateurId())
                    .orElseThrow(() -> new RuntimeException("Formateur non trouvé"));
            calendrier.setFormateur(formateur);
        }

        CalendrierFormateur updated = calendrierRepository.save(calendrier);
        return calendrierMapper.toDto(updated);
    }

    @Override
    public void deleteCalendrier(Long id) {
        calendrierRepository.deleteById(id);
    }
}
