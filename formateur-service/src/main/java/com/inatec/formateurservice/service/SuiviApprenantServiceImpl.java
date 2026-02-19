package com.inatec.formateurservice.service;

import org.springframework.stereotype.Service;
import com.inatec.formateurservice.entity.Formateur;
import com.inatec.formateurservice.entity.SuiviApprenant;
import com.inatec.formateurservice.repository.FormateurRepository;
import com.inatec.formateurservice.repository.SuiviApprenantRepository;
import com.inatec.formateurservice.dto.SuiviApprenantCreateDto;
import com.inatec.formateurservice.dto.SuiviApprenantDto;
import com.inatec.formateurservice.mapper.SuiviApprenantMapper;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class SuiviApprenantServiceImpl implements SuiviApprenantService {

    private final SuiviApprenantRepository suiviRepository;
    private final FormateurRepository formateurRepository;
    private final SuiviApprenantMapper suiviMapper;

    public SuiviApprenantServiceImpl(SuiviApprenantRepository suiviRepository,
                                    FormateurRepository formateurRepository,
                                    SuiviApprenantMapper suiviMapper) {
        this.suiviRepository = suiviRepository;
        this.formateurRepository = formateurRepository;
        this.suiviMapper = suiviMapper;
    }

    @Override
    public List<SuiviApprenantDto> getAllSuivis() {
        return suiviRepository.findAll().stream()
                .map(suiviMapper::toDto)
                .collect(Collectors.toList());
    }

    @Override
    public SuiviApprenantDto getSuiviById(Long id) {
        SuiviApprenant suivi = suiviRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Suivi non trouvé avec l'id: " + id));
        return suiviMapper.toDto(suivi);
    }

    @Override
    public List<SuiviApprenantDto> getSuivisByFormateur(Long formateurId) {
        return suiviRepository.findByFormateurId(formateurId).stream()
                .map(suiviMapper::toDto)
                .collect(Collectors.toList());
    }

    @Override
    public List<SuiviApprenantDto> getSuivisByApprenant(Long apprenantId) {
        return suiviRepository.findByApprenantId(apprenantId).stream()
                .map(suiviMapper::toDto)
                .collect(Collectors.toList());
    }

    @Override
    public List<SuiviApprenantDto> getSuivisByStatut(String statut) {
        return suiviRepository.findByStatut(statut).stream()
                .map(suiviMapper::toDto)
                .collect(Collectors.toList());
    }

    @Override
    public List<SuiviApprenantDto> getSuivisByType(String typeEntretien) {
        return suiviRepository.findByTypeEntretien(typeEntretien).stream()
                .map(suiviMapper::toDto)
                .collect(Collectors.toList());
    }

    @Override
    public List<SuiviApprenantDto> getSuivisByNiveau(String niveauProgression) {
        return suiviRepository.findByNiveauProgression(niveauProgression).stream()
                .map(suiviMapper::toDto)
                .collect(Collectors.toList());
    }

    @Override
    public SuiviApprenantDto createSuivi(SuiviApprenantCreateDto createDto) {
        SuiviApprenant suivi = new SuiviApprenant();
        suivi.setApprenantId(createDto.getApprenantId());
        suivi.setApprenantNom(createDto.getApprenantNom());
        suivi.setNiveauProgression(createDto.getNiveauProgression());
        suivi.setDateSuivi(createDto.getDateSuivi());
        suivi.setDateEntretien(createDto.getDateEntretien());
        suivi.setTypeEntretien(createDto.getTypeEntretien());
        suivi.setObjectifs(createDto.getObjectifs());
        suivi.setDifficultes(createDto.getDifficultes());
        suivi.setProgression(createDto.getProgression());
        suivi.setRecommandations(createDto.getRecommandations());
        suivi.setCommentaire(createDto.getCommentaire());
        suivi.setProchaineAction(createDto.getProchaineAction());
        suivi.setDateProchainSuivi(createDto.getDateProchainSuivi());
        suivi.setStatut(createDto.getStatut());

        if (createDto.getFormateurId() != null) {
            Formateur formateur = formateurRepository.findById(createDto.getFormateurId())
                    .orElseThrow(() -> new RuntimeException("Formateur non trouvé"));
            suivi.setFormateur(formateur);
        }

        SuiviApprenant saved = suiviRepository.save(suivi);
        return suiviMapper.toDto(saved);
    }

    @Override
    public SuiviApprenantDto updateSuivi(Long id, SuiviApprenantCreateDto updateDto) {
        SuiviApprenant suivi = suiviRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Suivi non trouvé avec l'id: " + id));

        suivi.setApprenantId(updateDto.getApprenantId());
        suivi.setApprenantNom(updateDto.getApprenantNom());
        suivi.setNiveauProgression(updateDto.getNiveauProgression());
        suivi.setDateSuivi(updateDto.getDateSuivi());
        suivi.setDateEntretien(updateDto.getDateEntretien());
        suivi.setTypeEntretien(updateDto.getTypeEntretien());
        suivi.setObjectifs(updateDto.getObjectifs());
        suivi.setDifficultes(updateDto.getDifficultes());
        suivi.setProgression(updateDto.getProgression());
        suivi.setRecommandations(updateDto.getRecommandations());
        suivi.setCommentaire(updateDto.getCommentaire());
        suivi.setProchaineAction(updateDto.getProchaineAction());
        suivi.setDateProchainSuivi(updateDto.getDateProchainSuivi());
        suivi.setStatut(updateDto.getStatut());

        if (updateDto.getFormateurId() != null) {
            Formateur formateur = formateurRepository.findById(updateDto.getFormateurId())
                    .orElseThrow(() -> new RuntimeException("Formateur non trouvé"));
            suivi.setFormateur(formateur);
        }

        SuiviApprenant updated = suiviRepository.save(suivi);
        return suiviMapper.toDto(updated);
    }

    @Override
    public void deleteSuivi(Long id) {
        suiviRepository.deleteById(id);
    }

    @Override
    public SuiviApprenantDto programmerProchainSuivi(Long id, int joursInterval) {
        SuiviApprenant suivi = suiviRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Suivi non trouvé avec l'id: " + id));
        suivi.programmerProchainSuivi(joursInterval);
        SuiviApprenant updated = suiviRepository.save(suivi);
        return suiviMapper.toDto(updated);
    }
}
