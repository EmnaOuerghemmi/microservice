package com.inatec.billingservice.service;

import com.inatec.billingservice.dto.LigneFactureCreateDto;
import com.inatec.billingservice.dto.LigneFactureDto;
import com.inatec.billingservice.entity.FactureFormateur;
import com.inatec.billingservice.entity.LigneFacture;
import com.inatec.billingservice.mapper.LigneFactureMapper;
import com.inatec.billingservice.repository.FactureFormateurRepository;
import com.inatec.billingservice.repository.LigneFactureRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class LigneFactureServiceImpl implements LigneFactureService {

    private final LigneFactureRepository ligneRepository;
    private final FactureFormateurRepository factureRepository;
    private final LigneFactureMapper ligneMapper;

    public LigneFactureServiceImpl(LigneFactureRepository ligneRepository,
                                  FactureFormateurRepository factureRepository,
                                  LigneFactureMapper ligneMapper) {
        this.ligneRepository = ligneRepository;
        this.factureRepository = factureRepository;
        this.ligneMapper = ligneMapper;
    }

    @Override
    public List<LigneFactureDto> getAllLignes() {
        return ligneRepository.findAll().stream()
                .map(ligneMapper::toDto)
                .collect(Collectors.toList());
    }

    @Override
    public LigneFactureDto getLigneById(Long id) {
        LigneFacture ligne = ligneRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Ligne de facture non trouvée avec l'id: " + id));
        return ligneMapper.toDto(ligne);
    }

    @Override
    public List<LigneFactureDto> getLignesByFacture(Long factureId) {
        return ligneRepository.findByFactureId(factureId).stream()
                .map(ligneMapper::toDto)
                .collect(Collectors.toList());
    }

    @Override
    public List<LigneFactureDto> getLignesByType(String typePrestation) {
        return ligneRepository.findByTypePrestation(typePrestation).stream()
                .map(ligneMapper::toDto)
                .collect(Collectors.toList());
    }

    @Override
    public LigneFactureDto createLigne(LigneFactureCreateDto createDto) {
        LigneFacture ligne = new LigneFacture();
        ligne.setDescription(createDto.getDescription());
        ligne.setDatePrestation(createDto.getDatePrestation());
        ligne.setHeures(createDto.getHeures());
        ligne.setTauxHoraire(createDto.getTauxHoraire());
        ligne.setTypePrestation(createDto.getTypePrestation());
        ligne.setReference(createDto.getReference());

        if (createDto.getFactureId() != null) {
            FactureFormateur facture = factureRepository.findById(createDto.getFactureId())
                    .orElseThrow(() -> new RuntimeException("Facture non trouvée"));
            ligne.setFacture(facture);
        }

        LigneFacture saved = ligneRepository.save(ligne);
        return ligneMapper.toDto(saved);
    }

    @Override
    public LigneFactureDto updateLigne(Long id, LigneFactureCreateDto updateDto) {
        LigneFacture ligne = ligneRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Ligne de facture non trouvée avec l'id: " + id));

        ligne.setDescription(updateDto.getDescription());
        ligne.setDatePrestation(updateDto.getDatePrestation());
        ligne.setHeures(updateDto.getHeures());
        ligne.setTauxHoraire(updateDto.getTauxHoraire());
        ligne.setTypePrestation(updateDto.getTypePrestation());
        ligne.setReference(updateDto.getReference());

        if (updateDto.getFactureId() != null) {
            FactureFormateur facture = factureRepository.findById(updateDto.getFactureId())
                    .orElseThrow(() -> new RuntimeException("Facture non trouvée"));
            ligne.setFacture(facture);
        }

        LigneFacture updated = ligneRepository.save(ligne);
        return ligneMapper.toDto(updated);
    }

    @Override
    public void deleteLigne(Long id) {
        ligneRepository.deleteById(id);
    }
}
