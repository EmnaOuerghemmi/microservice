package com.inatec.courseservice.service;

import com.inatec.courseservice.dto.LigneTableauCreateDto;
import com.inatec.courseservice.dto.LigneTableauDto;
import com.inatec.courseservice.entity.LigneTableau;
import com.inatec.courseservice.entity.TableauInteractif;
import com.inatec.courseservice.mapper.LigneTableauMapper;
import com.inatec.courseservice.repository.LigneTableauRepository;
import com.inatec.courseservice.repository.TableauInteractifRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class LigneTableauServiceImpl implements LigneTableauService {

    private final LigneTableauRepository ligneRepository;
    private final TableauInteractifRepository tableauRepository;
    private final LigneTableauMapper ligneMapper;

    public LigneTableauServiceImpl(LigneTableauRepository ligneRepository,
                                  TableauInteractifRepository tableauRepository,
                                  LigneTableauMapper ligneMapper) {
        this.ligneRepository = ligneRepository;
        this.tableauRepository = tableauRepository;
        this.ligneMapper = ligneMapper;
    }

    @Override
    public List<LigneTableauDto> getAllLignes() {
        return ligneRepository.findAll().stream()
                .map(ligneMapper::toDto)
                .collect(Collectors.toList());
    }

    @Override
    public LigneTableauDto getLigneById(Long id) {
        LigneTableau ligne = ligneRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Ligne non trouvée avec l'id: " + id));
        return ligneMapper.toDto(ligne);
    }

    @Override
    public List<LigneTableauDto> getLignesByTableau(Long tableauId) {
        return ligneRepository.findByTableauIdOrderByOrdreAsc(tableauId).stream()
                .map(ligneMapper::toDto)
                .collect(Collectors.toList());
    }

    @Override
    public List<LigneTableauDto> getLignesEpinglees(Long tableauId) {
        return ligneRepository.findByTableauIdAndEpinglee(tableauId, true).stream()
                .map(ligneMapper::toDto)
                .collect(Collectors.toList());
    }

    @Override
    public LigneTableauDto createLigne(LigneTableauCreateDto createDto) {
        LigneTableau ligne = new LigneTableau();
        ligne.setOrdre(createDto.getOrdre());
        ligne.setCellules(createDto.getCellules());
        ligne.setCouleur(createDto.getCouleur());
        ligne.setEpinglee(createDto.getEpinglee());
        ligne.setTags(createDto.getTags());

        if (createDto.getTableauId() != null) {
            TableauInteractif tableau = tableauRepository.findById(createDto.getTableauId())
                    .orElseThrow(() -> new RuntimeException("Tableau non trouvé"));
            ligne.setTableau(tableau);
        }

        LigneTableau saved = ligneRepository.save(ligne);
        return ligneMapper.toDto(saved);
    }

    @Override
    public LigneTableauDto updateLigne(Long id, LigneTableauCreateDto updateDto) {
        LigneTableau ligne = ligneRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Ligne non trouvée avec l'id: " + id));

        ligne.setOrdre(updateDto.getOrdre());
        ligne.setCellules(updateDto.getCellules());
        ligne.setCouleur(updateDto.getCouleur());
        ligne.setEpinglee(updateDto.getEpinglee());
        ligne.setTags(updateDto.getTags());

        LigneTableau updated = ligneRepository.save(ligne);
        return ligneMapper.toDto(updated);
    }

    @Override
    public void deleteLigne(Long id) {
        ligneRepository.deleteById(id);
    }

    @Override
    public LigneTableauDto basculerEpinglage(Long id) {
        LigneTableau ligne = ligneRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Ligne non trouvée avec l'id: " + id));
        ligne.basculerEpinglage();
        LigneTableau updated = ligneRepository.save(ligne);
        return ligneMapper.toDto(updated);
    }
}
