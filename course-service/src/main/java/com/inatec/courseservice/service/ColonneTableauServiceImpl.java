package com.inatec.courseservice.service;

import com.inatec.courseservice.dto.ColonneTableauCreateDto;
import com.inatec.courseservice.dto.ColonneTableauDto;
import com.inatec.courseservice.entity.ColonneTableau;
import com.inatec.courseservice.entity.TableauInteractif;
import com.inatec.courseservice.mapper.ColonneTableauMapper;
import com.inatec.courseservice.repository.ColonneTableauRepository;
import com.inatec.courseservice.repository.TableauInteractifRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class ColonneTableauServiceImpl implements ColonneTableauService {

    private final ColonneTableauRepository colonneRepository;
    private final TableauInteractifRepository tableauRepository;
    private final ColonneTableauMapper colonneMapper;

    public ColonneTableauServiceImpl(ColonneTableauRepository colonneRepository,
                                    TableauInteractifRepository tableauRepository,
                                    ColonneTableauMapper colonneMapper) {
        this.colonneRepository = colonneRepository;
        this.tableauRepository = tableauRepository;
        this.colonneMapper = colonneMapper;
    }

    @Override
    public List<ColonneTableauDto> getAllColonnes() {
        return colonneRepository.findAll().stream()
                .map(colonneMapper::toDto)
                .collect(Collectors.toList());
    }

    @Override
    public ColonneTableauDto getColonneById(Long id) {
        ColonneTableau colonne = colonneRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Colonne non trouvée avec l'id: " + id));
        return colonneMapper.toDto(colonne);
    }

    @Override
    public List<ColonneTableauDto> getColonnesByTableau(Long tableauId) {
        return colonneRepository.findByTableauIdOrderByOrdreAsc(tableauId).stream()
                .map(colonneMapper::toDto)
                .collect(Collectors.toList());
    }

    @Override
    public List<ColonneTableauDto> getColonnesByType(String type) {
        return colonneRepository.findByType(type).stream()
                .map(colonneMapper::toDto)
                .collect(Collectors.toList());
    }

    @Override
    public ColonneTableauDto createColonne(ColonneTableauCreateDto createDto) {
        ColonneTableau colonne = new ColonneTableau();
        colonne.setNom(createDto.getNom());
        colonne.setType(createDto.getType());
        colonne.setOrdre(createDto.getOrdre());
        colonne.setLargeur(createDto.getLargeur());
        colonne.setValidation(createDto.getValidation());
        colonne.setFormatage(createDto.getFormatage());
        colonne.setObligatoire(createDto.getObligatoire());
        colonne.setValeurParDefaut(createDto.getValeurParDefaut());
        colonne.setOptions(createDto.getOptions());

        if (createDto.getTableauId() != null) {
            TableauInteractif tableau = tableauRepository.findById(createDto.getTableauId())
                    .orElseThrow(() -> new RuntimeException("Tableau non trouvé"));
            colonne.setTableau(tableau);
        }

        ColonneTableau saved = colonneRepository.save(colonne);
        return colonneMapper.toDto(saved);
    }

    @Override
    public ColonneTableauDto updateColonne(Long id, ColonneTableauCreateDto updateDto) {
        ColonneTableau colonne = colonneRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Colonne non trouvée avec l'id: " + id));

        colonne.setNom(updateDto.getNom());
        colonne.setType(updateDto.getType());
        colonne.setOrdre(updateDto.getOrdre());
        colonne.setLargeur(updateDto.getLargeur());
        colonne.setValidation(updateDto.getValidation());
        colonne.setFormatage(updateDto.getFormatage());
        colonne.setObligatoire(updateDto.getObligatoire());
        colonne.setValeurParDefaut(updateDto.getValeurParDefaut());
        colonne.setOptions(updateDto.getOptions());

        ColonneTableau updated = colonneRepository.save(colonne);
        return colonneMapper.toDto(updated);
    }

    @Override
    public void deleteColonne(Long id) {
        colonneRepository.deleteById(id);
    }

    @Override
    public Boolean validerValeurColonne(Long colonneId, String valeur) {
        ColonneTableau colonne = colonneRepository.findById(colonneId)
                .orElseThrow(() -> new RuntimeException("Colonne non trouvée avec l'id: " + colonneId));
        return colonne.validerValeur(valeur);
    }
}
