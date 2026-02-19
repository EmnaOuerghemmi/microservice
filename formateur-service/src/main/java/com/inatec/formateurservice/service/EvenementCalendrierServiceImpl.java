package com.inatec.formateurservice.service;

import org.springframework.stereotype.Service;
import com.inatec.formateurservice.entity.CalendrierFormateur;
import com.inatec.formateurservice.entity.EvenementCalendrier;
import com.inatec.formateurservice.repository.CalendrierFormateurRepository;
import com.inatec.formateurservice.repository.EvenementCalendrierRepository;
import com.inatec.formateurservice.dto.EvenementCalendrierCreateDto;
import com.inatec.formateurservice.dto.EvenementCalendrierDto;
import com.inatec.formateurservice.mapper.EvenementCalendrierMapper;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class EvenementCalendrierServiceImpl implements EvenementCalendrierService {

    private final EvenementCalendrierRepository evenementRepository;
    private final CalendrierFormateurRepository calendrierRepository;
    private final EvenementCalendrierMapper evenementMapper;

    public EvenementCalendrierServiceImpl(EvenementCalendrierRepository evenementRepository,
                                         CalendrierFormateurRepository calendrierRepository,
                                         EvenementCalendrierMapper evenementMapper) {
        this.evenementRepository = evenementRepository;
        this.calendrierRepository = calendrierRepository;
        this.evenementMapper = evenementMapper;
    }

    @Override
    public List<EvenementCalendrierDto> getAllEvenements() {
        return evenementRepository.findAll().stream()
                .map(evenementMapper::toDto)
                .collect(Collectors.toList());
    }

    @Override
    public EvenementCalendrierDto getEvenementById(Long id) {
        EvenementCalendrier evenement = evenementRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Événement non trouvé avec l'id: " + id));
        return evenementMapper.toDto(evenement);
    }

    @Override
    public List<EvenementCalendrierDto> getEvenementsByCalendrier(Long calendrierId) {
        return evenementRepository.findByCalendrierId(calendrierId).stream()
                .map(evenementMapper::toDto)
                .collect(Collectors.toList());
    }

    @Override
    public List<EvenementCalendrierDto> getEvenementsByType(String type) {
        return evenementRepository.findByType(type).stream()
                .map(evenementMapper::toDto)
                .collect(Collectors.toList());
    }

    @Override
    public List<EvenementCalendrierDto> getEvenementsByStatut(String statut) {
        return evenementRepository.findByStatut(statut).stream()
                .map(evenementMapper::toDto)
                .collect(Collectors.toList());
    }

    @Override
    public List<EvenementCalendrierDto> getEvenementsByPeriode(LocalDateTime debut, LocalDateTime fin) {
        return evenementRepository.findByDateDebutBetween(debut, fin).stream()
                .map(evenementMapper::toDto)
                .collect(Collectors.toList());
    }

    @Override
    public EvenementCalendrierDto createEvenement(EvenementCalendrierCreateDto createDto) {
        EvenementCalendrier evenement = new EvenementCalendrier();
        evenement.setTitre(createDto.getTitre());
        evenement.setDescription(createDto.getDescription());
        evenement.setDateDebut(createDto.getDateDebut());
        evenement.setDateFin(createDto.getDateFin());
        evenement.setType(createDto.getType());
        evenement.setLieu(createDto.getLieu());
        evenement.setLienVisio(createDto.getLienVisio());
        evenement.setParticipants(createDto.getParticipants());
        evenement.setCouleur(createDto.getCouleur());
        evenement.setJourneeComplete(createDto.getJourneeComplete());
        evenement.setRecurrent(createDto.getRecurrent());
        evenement.setRecurrence(createDto.getRecurrence());
        evenement.setRappelMinutes(createDto.getRappelMinutes());
        evenement.setStatut(createDto.getStatut());
        evenement.setNotes(createDto.getNotes());

        if (createDto.getCalendrierId() != null) {
            CalendrierFormateur calendrier = calendrierRepository.findById(createDto.getCalendrierId())
                    .orElseThrow(() -> new RuntimeException("Calendrier non trouvé"));
            evenement.setCalendrier(calendrier);
        }

        EvenementCalendrier saved = evenementRepository.save(evenement);
        return evenementMapper.toDto(saved);
    }

    @Override
    public EvenementCalendrierDto updateEvenement(Long id, EvenementCalendrierCreateDto updateDto) {
        EvenementCalendrier evenement = evenementRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Événement non trouvé avec l'id: " + id));

        evenement.setTitre(updateDto.getTitre());
        evenement.setDescription(updateDto.getDescription());
        evenement.setDateDebut(updateDto.getDateDebut());
        evenement.setDateFin(updateDto.getDateFin());
        evenement.setType(updateDto.getType());
        evenement.setLieu(updateDto.getLieu());
        evenement.setLienVisio(updateDto.getLienVisio());
        evenement.setParticipants(updateDto.getParticipants());
        evenement.setCouleur(updateDto.getCouleur());
        evenement.setJourneeComplete(updateDto.getJourneeComplete());
        evenement.setRecurrent(updateDto.getRecurrent());
        evenement.setRecurrence(updateDto.getRecurrence());
        evenement.setRappelMinutes(updateDto.getRappelMinutes());
        evenement.setStatut(updateDto.getStatut());
        evenement.setNotes(updateDto.getNotes());

        if (updateDto.getCalendrierId() != null) {
            CalendrierFormateur calendrier = calendrierRepository.findById(updateDto.getCalendrierId())
                    .orElseThrow(() -> new RuntimeException("Calendrier non trouvé"));
            evenement.setCalendrier(calendrier);
        }

        EvenementCalendrier updated = evenementRepository.save(evenement);
        return evenementMapper.toDto(updated);
    }

    @Override
    public void deleteEvenement(Long id) {
        evenementRepository.deleteById(id);
    }
}
