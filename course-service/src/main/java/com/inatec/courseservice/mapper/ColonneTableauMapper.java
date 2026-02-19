package com.inatec.courseservice.mapper;

import com.inatec.courseservice.dto.ColonneTableauDto;
import com.inatec.courseservice.entity.ColonneTableau;
import org.springframework.stereotype.Component;

@Component
public class ColonneTableauMapper {
    public ColonneTableauDto toDto(ColonneTableau entity) {
        ColonneTableauDto dto = new ColonneTableauDto();
        dto.setId(entity.getId());
        dto.setTableauId(entity.getTableau() != null ? entity.getTableau().getId() : null);
        dto.setTableauTitre(entity.getTableau() != null ? entity.getTableau().getTitre() : null);
        dto.setNom(entity.getNom());
        dto.setType(entity.getType());
        dto.setOrdre(entity.getOrdre());
        dto.setLargeur(entity.getLargeur());
        dto.setValidation(entity.getValidation());
        dto.setFormatage(entity.getFormatage());
        dto.setObligatoire(entity.getObligatoire());
        dto.setValeurParDefaut(entity.getValeurParDefaut());
        dto.setOptions(entity.getOptions());
        dto.setDateCreation(entity.getDateCreation());
        return dto;
    }
}
