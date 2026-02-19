package com.inatec.courseservice.mapper;

import com.inatec.courseservice.dto.BlocImageDto;
import com.inatec.courseservice.entity.BlocImage;
import org.springframework.stereotype.Component;

@Component
public class BlocImageMapper {
    public BlocImageDto toDto(BlocImage entity) {
        BlocImageDto dto = new BlocImageDto();
        dto.setId(entity.getId());
        dto.setElementId(entity.getElement() != null ? entity.getElement().getId() : null);
        dto.setUrl(entity.getUrl());
        dto.setTitre(entity.getTitre());
        dto.setLegende(entity.getLegende());
        dto.setTexteAlternatif(entity.getTexteAlternatif());
        dto.setLargeur(entity.getLargeur());
        dto.setHauteur(entity.getHauteur());
        dto.setAlignement(entity.getAlignement());
        dto.setResponsive(entity.getResponsive());
        dto.setEffet(entity.getEffet());
        dto.setFiltres(entity.getFiltres());
        dto.setLien(entity.getLien());
        dto.setZoomActive(entity.getZoomActive());
        dto.setRatio(entity.obtenirRatio());
        dto.setDateCreation(entity.getDateCreation());
        dto.setDateModification(entity.getDateModification());
        return dto;
    }
}
