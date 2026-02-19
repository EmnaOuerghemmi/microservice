package com.inatec.formateurservice.service;

import org.springframework.stereotype.Service;
import com.inatec.formateurservice.entity.Formateur;
import com.inatec.formateurservice.repository.FormateurRepository;
import com.inatec.formateurservice.dto.FormateurCreateDto;
import com.inatec.formateurservice.dto.FormateurDto;
import com.inatec.formateurservice.mapper.FormateurMapper;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class FormateurServiceImpl implements FormateurService {

    private final FormateurRepository formateurRepository;
    private final FormateurMapper formateurMapper;

    public FormateurServiceImpl(FormateurRepository formateurRepository,
                               FormateurMapper formateurMapper) {
        this.formateurRepository = formateurRepository;
        this.formateurMapper = formateurMapper;
    }

    @Override
    public List<FormateurDto> getAllFormateurs() {
        return formateurRepository.findAll().stream()
                .map(formateurMapper::toDto)
                .collect(Collectors.toList());
    }

    @Override
    public FormateurDto getFormateurById(Long id) {
        Formateur formateur = formateurRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Formateur non trouvé avec l'id: " + id));
        return formateurMapper.toDto(formateur);
    }

    @Override
    public FormateurDto getFormateurByUtilisateurId(Long utilisateurId) {
        Formateur formateur = formateurRepository.findByUtilisateurId(utilisateurId)
                .orElseThrow(() -> new RuntimeException("Formateur non trouvé pour l'utilisateur: " + utilisateurId));
        return formateurMapper.toDto(formateur);
    }

    @Override
    public List<FormateurDto> getFormateursBySpecialite(String specialite) {
        return formateurRepository.findBySpecialite(specialite).stream()
                .map(formateurMapper::toDto)
                .collect(Collectors.toList());
    }

    @Override
    public List<FormateurDto> getFormateursByNiveauExpertise(String niveauExpertise) {
        return formateurRepository.findByNiveauExpertise(niveauExpertise).stream()
                .map(formateurMapper::toDto)
                .collect(Collectors.toList());
    }

    @Override
    public List<FormateurDto> getFormateursByStatut(String statut) {
        return formateurRepository.findByStatut(statut).stream()
                .map(formateurMapper::toDto)
                .collect(Collectors.toList());
    }

    @Override
    public FormateurDto createFormateur(FormateurCreateDto createDto) {
        Formateur formateur = new Formateur();
        formateur.setUtilisateurId(createDto.getUtilisateurId());
        formateur.setSpecialite(createDto.getSpecialite());
        formateur.setNiveauExpertise(createDto.getNiveauExpertise());
        formateur.setTarifHoraire(createDto.getTarifHoraire());
        formateur.setTypeContrat(createDto.getTypeContrat());
        formateur.setDateEmbauche(createDto.getDateEmbauche());
        formateur.setStatut(createDto.getStatut());
        formateur.setBio(createDto.getBio());
        formateur.setCvPath(createDto.getCvPath());
        formateur.setPreferencesEditeur(createDto.getPreferencesEditeur());

        Formateur saved = formateurRepository.save(formateur);
        return formateurMapper.toDto(saved);
    }

    @Override
    public FormateurDto updateFormateur(Long id, FormateurCreateDto updateDto) {
        Formateur formateur = formateurRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Formateur non trouvé avec l'id: " + id));

        formateur.setUtilisateurId(updateDto.getUtilisateurId());
        formateur.setSpecialite(updateDto.getSpecialite());
        formateur.setNiveauExpertise(updateDto.getNiveauExpertise());
        formateur.setTarifHoraire(updateDto.getTarifHoraire());
        formateur.setTypeContrat(updateDto.getTypeContrat());
        formateur.setDateEmbauche(updateDto.getDateEmbauche());
        formateur.setStatut(updateDto.getStatut());
        formateur.setBio(updateDto.getBio());
        formateur.setCvPath(updateDto.getCvPath());
        formateur.setPreferencesEditeur(updateDto.getPreferencesEditeur());

        Formateur updated = formateurRepository.save(formateur);
        return formateurMapper.toDto(updated);
    }

    @Override
    public void deleteFormateur(Long id) {
        formateurRepository.deleteById(id);
    }

    @Override
    public Float calculerCoutSession(Long formateurId, Integer heures) {
        Formateur formateur = formateurRepository.findById(formateurId)
                .orElseThrow(() -> new RuntimeException("Formateur non trouvé"));
        return formateur.calculerCoutSession(heures);
    }
}
