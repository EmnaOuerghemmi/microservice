package com.inatec.courseservice.mapper;

import com.inatec.courseservice.dto.TableauInteractifDto;
import com.inatec.courseservice.entity.TableauInteractif;
import org.springframework.stereotype.Component;

@Component
public class TableauInteractifMapper {
    public TableauInteractifDto toDto(TableauInteractif entity) {
        TableauInteractifDto dto = new TableauInteractifDto();
        dto.setId(entity.getId());
        dto.setCoursId(entity.getCours() != null ? entity.getCours().getId() : null);
        dto.setCoursTitre(entity.getCours() != null ? entity.getCours().getTitre() : null);
        dto.setTitre(entity.getTitre());
        dto.setDescription(entity.getDescription());
        dto.setFeuilles(entity.getFeuilles());
        dto.setFeuilleActive(entity.getFeuilleActive());
        dto.setPartage(entity.getPartage());
        dto.setModeEdition(entity.getModeEdition());
        dto.setStyleGlobal(entity.getStyleGlobal());
        dto.setNombreCellules(entity.compterCellules());
        dto.setDateCreation(entity.getDateCreation());
        dto.setDateModification(entity.getDateModification());
        return dto;
    }
}
