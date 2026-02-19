package com.inatec.courseservice.mapper;

import com.inatec.courseservice.dto.ElementCoursDto;
import com.inatec.courseservice.entity.ElementCours;
import org.springframework.stereotype.Component;

@Component
public class ElementCoursMapper {
    public ElementCoursDto toDto(ElementCours entity) {
        ElementCoursDto dto = new ElementCoursDto();
        dto.setId(entity.getId());
        dto.setModuleId(entity.getModule() != null ? entity.getModule().getId() : null);
        dto.setModuleTitre(entity.getModule() != null ? entity.getModule().getTitre() : null);
        dto.setType(entity.getType());
        dto.setOrdre(entity.getOrdre());
        dto.setContenu(entity.getContenu());
        dto.setStyle(entity.getStyle());
        dto.setConfig(entity.getConfig());
        dto.setVisible(entity.getVisible());
        dto.setAlignement(entity.getAlignement());
        dto.setLargeur(entity.getLargeur());
        dto.setHauteur(entity.getHauteur());
        dto.setAnimation(entity.getAnimation());
        dto.setDateCreation(entity.getDateCreation());
        dto.setDateModification(entity.getDateModification());
        return dto;
    }
}
