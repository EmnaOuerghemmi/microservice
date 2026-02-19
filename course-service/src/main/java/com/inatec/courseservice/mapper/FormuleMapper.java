package com.inatec.courseservice.mapper;

import com.inatec.courseservice.dto.FormuleDto;
import com.inatec.courseservice.entity.Formule;
import org.springframework.stereotype.Component;

@Component
public class FormuleMapper {
    public FormuleDto toDto(Formule entity) {
        FormuleDto dto = new FormuleDto();
        dto.setId(entity.getId());
        dto.setTableauId(entity.getTableau() != null ? entity.getTableau().getId() : null);
        dto.setTableauTitre(entity.getTableau() != null ? entity.getTableau().getTitre() : null);
        dto.setExpression(entity.getExpression());
        dto.setCelluleCible(entity.getCelluleCible());
        dto.setCellulesReferentes(entity.getCellulesReferentes());
        dto.setTypeResultat(entity.getTypeResultat());
        dto.setActif(entity.getActif());
        dto.setErreur(entity.getErreur());
        dto.setResultatCalcul(entity.calculer());
        dto.setDateCreation(entity.getDateCreation());
        dto.setDateModification(entity.getDateModification());
        return dto;
    }
}
