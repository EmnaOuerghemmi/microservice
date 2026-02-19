package com.inatec.courseservice.mapper;

import com.inatec.courseservice.dto.LigneTableauDto;
import com.inatec.courseservice.entity.LigneTableau;
import org.springframework.stereotype.Component;

@Component
public class LigneTableauMapper {
    public LigneTableauDto toDto(LigneTableau entity) {
        LigneTableauDto dto = new LigneTableauDto();
        dto.setId(entity.getId());
        dto.setTableauId(entity.getTableau() != null ? entity.getTableau().getId() : null);
        dto.setTableauTitre(entity.getTableau() != null ? entity.getTableau().getTitre() : null);
        dto.setOrdre(entity.getOrdre());
        dto.setCellules(entity.getCellules());
        dto.setCouleur(entity.getCouleur());
        dto.setEpinglee(entity.getEpinglee());
        dto.setTags(entity.getTags());
        dto.setDateCreation(entity.getDateCreation());
        dto.setDateModification(entity.getDateModification());
        return dto;
    }
}
