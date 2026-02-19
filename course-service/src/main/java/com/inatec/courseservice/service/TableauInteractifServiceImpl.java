package com.inatec.courseservice.service;

import com.inatec.courseservice.dto.TableauInteractifCreateDto;
import com.inatec.courseservice.dto.TableauInteractifDto;
import com.inatec.courseservice.entity.CoursFormateur;
import com.inatec.courseservice.entity.TableauInteractif;
import com.inatec.courseservice.mapper.TableauInteractifMapper;
import com.inatec.courseservice.repository.CoursFormateurRepository;
import com.inatec.courseservice.repository.TableauInteractifRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class TableauInteractifServiceImpl implements TableauInteractifService {

    private final TableauInteractifRepository tableauRepository;
    private final CoursFormateurRepository coursRepository;
    private final TableauInteractifMapper tableauMapper;

    public TableauInteractifServiceImpl(TableauInteractifRepository tableauRepository,
                                       CoursFormateurRepository coursRepository,
                                       TableauInteractifMapper tableauMapper) {
        this.tableauRepository = tableauRepository;
        this.coursRepository = coursRepository;
        this.tableauMapper = tableauMapper;
    }

    @Override
    public List<TableauInteractifDto> getAllTableaux() {
        return tableauRepository.findAll().stream()
                .map(tableauMapper::toDto)
                .collect(Collectors.toList());
    }

    @Override
    public TableauInteractifDto getTableauById(Long id) {
        TableauInteractif tableau = tableauRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Tableau non trouvé avec l'id: " + id));
        return tableauMapper.toDto(tableau);
    }

    @Override
    public List<TableauInteractifDto> getTableauxByCours(Long coursId) {
        return tableauRepository.findByCoursId(coursId).stream()
                .map(tableauMapper::toDto)
                .collect(Collectors.toList());
    }

    @Override
    public List<TableauInteractifDto> getTableauxPartages() {
        return tableauRepository.findByPartage(true).stream()
                .map(tableauMapper::toDto)
                .collect(Collectors.toList());
    }

    @Override
    public TableauInteractifDto createTableau(TableauInteractifCreateDto createDto) {
        TableauInteractif tableau = new TableauInteractif();
        tableau.setTitre(createDto.getTitre());
        tableau.setDescription(createDto.getDescription());
        tableau.setFeuilles(createDto.getFeuilles());
        tableau.setFeuilleActive(createDto.getFeuilleActive());
        tableau.setPartage(createDto.getPartage());
        tableau.setModeEdition(createDto.getModeEdition());
        tableau.setStyleGlobal(createDto.getStyleGlobal());

        if (createDto.getCoursId() != null) {
            CoursFormateur cours = coursRepository.findById(createDto.getCoursId())
                    .orElseThrow(() -> new RuntimeException("Cours non trouvé"));
            tableau.setCours(cours);
        }

        TableauInteractif saved = tableauRepository.save(tableau);
        return tableauMapper.toDto(saved);
    }

    @Override
    public TableauInteractifDto updateTableau(Long id, TableauInteractifCreateDto updateDto) {
        TableauInteractif tableau = tableauRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Tableau non trouvé avec l'id: " + id));

        tableau.setTitre(updateDto.getTitre());
        tableau.setDescription(updateDto.getDescription());
        tableau.setFeuilles(updateDto.getFeuilles());
        tableau.setFeuilleActive(updateDto.getFeuilleActive());
        tableau.setPartage(updateDto.getPartage());
        tableau.setModeEdition(updateDto.getModeEdition());
        tableau.setStyleGlobal(updateDto.getStyleGlobal());

        TableauInteractif updated = tableauRepository.save(tableau);
        return tableauMapper.toDto(updated);
    }

    @Override
    public void deleteTableau(Long id) {
        tableauRepository.deleteById(id);
    }
}
