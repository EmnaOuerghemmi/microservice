package com.inatec.courseservice.mapper;

import com.inatec.courseservice.dto.BlocFichierDto;
import com.inatec.courseservice.entity.BlocFichier;
import org.springframework.stereotype.Component;

@Component
public class BlocFichierMapper {
    public BlocFichierDto toDto(BlocFichier entity) {
        BlocFichierDto dto = new BlocFichierDto();
        dto.setId(entity.getId());
        dto.setElementId(entity.getElement() != null ? entity.getElement().getId() : null);
        dto.setUrl(entity.getUrl());
        dto.setNom(entity.getNom());
        dto.setType(entity.getType());
        dto.setTaille(entity.getTaille());
        dto.setDescription(entity.getDescription());
        dto.setIcone(entity.getIcone());
        dto.setTelechargeable(entity.getTelechargeable());
        dto.setPrevisualisation(entity.getPrevisualisation());
        dto.setNombreTelechargements(entity.getNombreTelechargements());
        dto.setTailleFormatee(entity.obtenirTailleFormatee());
        dto.setDateCreation(entity.getDateCreation());
        dto.setDateModification(entity.getDateModification());
        return dto;
    }
}
