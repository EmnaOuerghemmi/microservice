package com.inatec.billingservice.service;

import com.inatec.billingservice.dto.FactureFormateurCreateDto;
import com.inatec.billingservice.dto.FactureFormateurDto;
import com.inatec.billingservice.entity.FactureFormateur;
import com.inatec.billingservice.mapper.FactureFormateurMapper;
import com.inatec.billingservice.repository.FactureFormateurRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class FactureFormateurServiceImpl implements FactureFormateurService {

    private final FactureFormateurRepository factureRepository;
    private final FactureFormateurMapper factureMapper;

    public FactureFormateurServiceImpl(FactureFormateurRepository factureRepository,
                                      FactureFormateurMapper factureMapper) {
        this.factureRepository = factureRepository;
        this.factureMapper = factureMapper;
    }

    @Override
    public List<FactureFormateurDto> getAllFactures() {
        return factureRepository.findAll().stream()
                .map(factureMapper::toDto)
                .collect(Collectors.toList());
    }

    @Override
    public FactureFormateurDto getFactureById(Long id) {
        FactureFormateur facture = factureRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Facture non trouvée avec l'id: " + id));
        return factureMapper.toDto(facture);
    }

    @Override
    public List<FactureFormateurDto> getFacturesByFormateur(Long formateurId) {
        return factureRepository.findByFormateurId(formateurId).stream()
                .map(factureMapper::toDto)
                .collect(Collectors.toList());
    }

    @Override
    public List<FactureFormateurDto> getFacturesByStatut(String statut) {
        return factureRepository.findByStatut(statut).stream()
                .map(factureMapper::toDto)
                .collect(Collectors.toList());
    }

    @Override
    public FactureFormateurDto getFactureByNumero(String numeroFacture) {
        FactureFormateur facture = factureRepository.findByNumeroFacture(numeroFacture);
        return factureMapper.toDto(facture);
    }

    @Override
    public FactureFormateurDto createFacture(FactureFormateurCreateDto createDto) {
        FactureFormateur facture = new FactureFormateur();
        facture.setNumeroFacture(createDto.getNumeroFacture());
        facture.setPeriode(createDto.getPeriode());
        facture.setDateDebut(createDto.getDateDebut());
        facture.setDateFin(createDto.getDateFin());
        facture.setDateEmission(createDto.getDateEmission());
        facture.setDateEcheance(createDto.getDateEcheance());
        facture.setHeuresRealisees(createDto.getHeuresRealisees());
        facture.setMontantHT(createDto.getMontantHT());
        facture.setMontantTVA(createDto.getMontantTVA());
        facture.setMontantTTC(createDto.getMontantTTC());
        facture.setStatut(createDto.getStatut());
        facture.setCommentaire(createDto.getCommentaire());
        facture.setFormateurId(createDto.getFormateurId());

        FactureFormateur saved = factureRepository.save(facture);
        return factureMapper.toDto(saved);
    }

    @Override
    public FactureFormateurDto updateFacture(Long id, FactureFormateurCreateDto updateDto) {
        FactureFormateur facture = factureRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Facture non trouvée avec l'id: " + id));

        facture.setNumeroFacture(updateDto.getNumeroFacture());
        facture.setPeriode(updateDto.getPeriode());
        facture.setDateDebut(updateDto.getDateDebut());
        facture.setDateFin(updateDto.getDateFin());
        facture.setDateEmission(updateDto.getDateEmission());
        facture.setDateEcheance(updateDto.getDateEcheance());
        facture.setHeuresRealisees(updateDto.getHeuresRealisees());
        facture.setMontantHT(updateDto.getMontantHT());
        facture.setMontantTVA(updateDto.getMontantTVA());
        facture.setMontantTTC(updateDto.getMontantTTC());
        facture.setStatut(updateDto.getStatut());
        facture.setCommentaire(updateDto.getCommentaire());
        facture.setFormateurId(updateDto.getFormateurId());

        FactureFormateur updated = factureRepository.save(facture);
        return factureMapper.toDto(updated);
    }

    @Override
    public void deleteFacture(Long id) {
        factureRepository.deleteById(id);
    }

    @Override
    public FactureFormateurDto calculerTotalFacture(Long id) {
        FactureFormateur facture = factureRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Facture non trouvée"));
        facture.calculerTotal();
        FactureFormateur updated = factureRepository.save(facture);
        return factureMapper.toDto(updated);
    }

    @Override
    public FactureFormateurDto changerStatut(Long id, String nouveauStatut) {
        FactureFormateur facture = factureRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Facture non trouvée"));
        facture.setStatut(nouveauStatut);
        FactureFormateur updated = factureRepository.save(facture);
        return factureMapper.toDto(updated);
    }
}
