package com.inatec.courseservice.service;

import com.inatec.courseservice.dto.FormuleCreateDto;
import com.inatec.courseservice.dto.FormuleDto;
import com.inatec.courseservice.entity.Formule;
import com.inatec.courseservice.entity.TableauInteractif;
import com.inatec.courseservice.mapper.FormuleMapper;
import com.inatec.courseservice.repository.FormuleRepository;
import com.inatec.courseservice.repository.TableauInteractifRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class FormuleServiceImpl implements FormuleService {

    private final FormuleRepository formuleRepository;
    private final TableauInteractifRepository tableauRepository;
    private final FormuleMapper formuleMapper;

    public FormuleServiceImpl(FormuleRepository formuleRepository,
                             TableauInteractifRepository tableauRepository,
                             FormuleMapper formuleMapper) {
        this.formuleRepository = formuleRepository;
        this.tableauRepository = tableauRepository;
        this.formuleMapper = formuleMapper;
    }

    @Override
    public List<FormuleDto> getAllFormules() {
        return formuleRepository.findAll().stream()
                .map(formuleMapper::toDto)
                .collect(Collectors.toList());
    }

    @Override
    public FormuleDto getFormuleById(Long id) {
        Formule formule = formuleRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Formule non trouvée avec l'id: " + id));
        return formuleMapper.toDto(formule);
    }

    @Override
    public List<FormuleDto> getFormulesByTableau(Long tableauId) {
        return formuleRepository.findByTableauId(tableauId).stream()
                .map(formuleMapper::toDto)
                .collect(Collectors.toList());
    }

    @Override
    public FormuleDto getFormuleByCellule(String celluleCible) {
        Formule formule = formuleRepository.findByCelluleCible(celluleCible)
                .orElseThrow(() -> new RuntimeException("Formule non trouvée pour la cellule: " + celluleCible));
        return formuleMapper.toDto(formule);
    }

    @Override
    public List<FormuleDto> getFormulesActives(Long tableauId) {
        return formuleRepository.findByTableauIdAndActif(tableauId, true).stream()
                .map(formuleMapper::toDto)
                .collect(Collectors.toList());
    }

    @Override
    public FormuleDto createFormule(FormuleCreateDto createDto) {
        Formule formule = new Formule();
        formule.setExpression(createDto.getExpression());
        formule.setCelluleCible(createDto.getCelluleCible());
        formule.setCellulesReferentes(createDto.getCellulesReferentes());
        formule.setTypeResultat(createDto.getTypeResultat());
        formule.setActif(createDto.getActif());

        if (createDto.getTableauId() != null) {
            TableauInteractif tableau = tableauRepository.findById(createDto.getTableauId())
                    .orElseThrow(() -> new RuntimeException("Tableau non trouvé"));
            formule.setTableau(tableau);
        }

        formule.validerSyntaxe();

        Formule saved = formuleRepository.save(formule);
        return formuleMapper.toDto(saved);
    }

    @Override
    public FormuleDto updateFormule(Long id, FormuleCreateDto updateDto) {
        Formule formule = formuleRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Formule non trouvée avec l'id: " + id));

        formule.setExpression(updateDto.getExpression());
        formule.setCelluleCible(updateDto.getCelluleCible());
        formule.setCellulesReferentes(updateDto.getCellulesReferentes());
        formule.setTypeResultat(updateDto.getTypeResultat());
        formule.setActif(updateDto.getActif());

        formule.validerSyntaxe();

        Formule updated = formuleRepository.save(formule);
        return formuleMapper.toDto(updated);
    }

    @Override
    public void deleteFormule(Long id) {
        formuleRepository.deleteById(id);
    }

    @Override
    public Boolean validerFormule(Long id) {
        Formule formule = formuleRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Formule non trouvée avec l'id: " + id));
        return formule.validerSyntaxe();
    }
}
