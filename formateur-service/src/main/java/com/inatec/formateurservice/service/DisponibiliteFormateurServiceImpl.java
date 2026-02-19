package com.inatec.formateurservice.service;

import org.springframework.stereotype.Service;
import com.inatec.formateurservice.entity.DisponibiliteFormateur;
import com.inatec.formateurservice.entity.Formateur;
import com.inatec.formateurservice.repository.DisponibiliteFormateurRepository;
import com.inatec.formateurservice.repository.FormateurRepository;
import com.inatec.formateurservice.dto.DisponibiliteFormateurCreateDto;
import com.inatec.formateurservice.dto.DisponibiliteFormateurDto;
import com.inatec.formateurservice.mapper.DisponibiliteFormateurMapper;

import java.time.LocalTime;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class DisponibiliteFormateurServiceImpl implements DisponibiliteFormateurService {

    private final DisponibiliteFormateurRepository disponibiliteRepository;
    private final FormateurRepository formateurRepository;
    private final DisponibiliteFormateurMapper disponibiliteMapper;

    public DisponibiliteFormateurServiceImpl(DisponibiliteFormateurRepository disponibiliteRepository,
                                            FormateurRepository formateurRepository,
                                            DisponibiliteFormateurMapper disponibiliteMapper) {
        this.disponibiliteRepository = disponibiliteRepository;
        this.formateurRepository = formateurRepository;
        this.disponibiliteMapper = disponibiliteMapper;
    }

    @Override
    public List<DisponibiliteFormateurDto> getAllDisponibilites() {
        return disponibiliteRepository.findAll().stream()
                .map(disponibiliteMapper::toDto)
                .collect(Collectors.toList());
    }

    @Override
    public DisponibiliteFormateurDto getDisponibiliteById(Long id) {
        DisponibiliteFormateur disponibilite = disponibiliteRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Disponibilité non trouvée avec l'id: " + id));
        return disponibiliteMapper.toDto(disponibilite);
    }

    @Override
    public List<DisponibiliteFormateurDto> getDisponibilitesByFormateur(Long formateurId) {
        return disponibiliteRepository.findByFormateurId(formateurId).stream()
                .map(disponibiliteMapper::toDto)
                .collect(Collectors.toList());
    }

    @Override
    public List<DisponibiliteFormateurDto> getDisponibilitesByJour(String jourSemaine) {
        return disponibiliteRepository.findByJourSemaine(jourSemaine).stream()
                .map(disponibiliteMapper::toDto)
                .collect(Collectors.toList());
    }

    @Override
    public DisponibiliteFormateurDto createDisponibilite(DisponibiliteFormateurCreateDto createDto) {
        DisponibiliteFormateur disponibilite = new DisponibiliteFormateur();
        disponibilite.setJourSemaine(createDto.getJourSemaine());
        disponibilite.setHeureDebut(createDto.getHeureDebut());
        disponibilite.setHeureFin(createDto.getHeureFin());
        disponibilite.setTypeDisponibilite(createDto.getTypeDisponibilite());
        disponibilite.setCommentaire(createDto.getCommentaire());

        if (createDto.getFormateurId() != null) {
            Formateur formateur = formateurRepository.findById(createDto.getFormateurId())
                    .orElseThrow(() -> new RuntimeException("Formateur non trouvé"));
            disponibilite.setFormateur(formateur);
        }

        DisponibiliteFormateur saved = disponibiliteRepository.save(disponibilite);
        return disponibiliteMapper.toDto(saved);
    }

    @Override
    public DisponibiliteFormateurDto updateDisponibilite(Long id, DisponibiliteFormateurCreateDto updateDto) {
        DisponibiliteFormateur disponibilite = disponibiliteRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Disponibilité non trouvée avec l'id: " + id));

        disponibilite.setJourSemaine(updateDto.getJourSemaine());
        disponibilite.setHeureDebut(updateDto.getHeureDebut());
        disponibilite.setHeureFin(updateDto.getHeureFin());
        disponibilite.setTypeDisponibilite(updateDto.getTypeDisponibilite());
        disponibilite.setCommentaire(updateDto.getCommentaire());

        if (updateDto.getFormateurId() != null) {
            Formateur formateur = formateurRepository.findById(updateDto.getFormateurId())
                    .orElseThrow(() -> new RuntimeException("Formateur non trouvé"));
            disponibilite.setFormateur(formateur);
        }

        DisponibiliteFormateur updated = disponibiliteRepository.save(disponibilite);
        return disponibiliteMapper.toDto(updated);
    }

    @Override
    public void deleteDisponibilite(Long id) {
        disponibiliteRepository.deleteById(id);
    }

    @Override
    public boolean verifierDisponibilite(Long formateurId, String jourSemaine, LocalTime heure) {
        List<DisponibiliteFormateur> disponibilites = disponibiliteRepository
                .findByFormateurIdAndJourSemaine(formateurId, jourSemaine);
        return disponibilites.stream().anyMatch(d -> d.estDisponible(heure));
    }
}
