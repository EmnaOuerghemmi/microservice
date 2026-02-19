package com.inatec.courseservice.mapper;

import com.inatec.courseservice.dto.BlocVideoDto;
import com.inatec.courseservice.entity.BlocVideo;
import org.springframework.stereotype.Component;

@Component
public class BlocVideoMapper {
    public BlocVideoDto toDto(BlocVideo entity) {
        BlocVideoDto dto = new BlocVideoDto();
        dto.setId(entity.getId());
        dto.setElementId(entity.getElement() != null ? entity.getElement().getId() : null);
        dto.setUrl(entity.getUrl());
        dto.setTitre(entity.getTitre());
        dto.setPlateforme(entity.getPlateforme());
        dto.setDuree(entity.getDuree());
        dto.setLargeur(entity.getLargeur());
        dto.setHauteur(entity.getHauteur());
        dto.setAutoPlay(entity.getAutoPlay());
        dto.setLoop(entity.getLoop());
        dto.setControls(entity.getControls());
        dto.setMiniature(entity.getMiniature());
        dto.setSousTitres(entity.getSousTitres());
        dto.setQualite(entity.getQualite());
        dto.setDureeFormatee(entity.obtenirDureeFormatee());
        dto.setDateCreation(entity.getDateCreation());
        dto.setDateModification(entity.getDateModification());
        return dto;
    }
}
