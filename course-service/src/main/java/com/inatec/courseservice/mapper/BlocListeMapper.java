package com.inatec.courseservice.mapper;

import com.inatec.courseservice.dto.BlocListeDto;
import com.inatec.courseservice.entity.BlocListe;
import org.springframework.stereotype.Component;

@Component
public class BlocListeMapper {
    public BlocListeDto toDto(BlocListe entity) {
        BlocListeDto dto = new BlocListeDto();
        dto.setId(entity.getId());
        dto.setElementId(entity.getElement() != null ? entity.getElement().getId() : null);
        dto.setElements(entity.getElements());
        dto.setType(entity.getType());
        dto.setStylePuces(entity.getStylePuces());
        dto.setCouleur(entity.getCouleur());
        dto.setImbriquee(entity.getImbriquee());
        dto.setIcones(entity.getIcones());
        dto.setEspacement(entity.getEspacement());
        dto.setIndentation(entity.getIndentation());
        dto.setNombreElements(entity.compterElements());
        dto.setDateCreation(entity.getDateCreation());
        dto.setDateModification(entity.getDateModification());
        return dto;
    }
}
