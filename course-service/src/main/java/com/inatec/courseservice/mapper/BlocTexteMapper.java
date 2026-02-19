package com.inatec.courseservice.mapper;

import com.inatec.courseservice.dto.BlocTexteDto;
import com.inatec.courseservice.entity.BlocTexte;
import org.springframework.stereotype.Component;

@Component
public class BlocTexteMapper {
    public BlocTexteDto toDto(BlocTexte entity) {
        BlocTexteDto dto = new BlocTexteDto();
        dto.setId(entity.getId());
        dto.setElementId(entity.getElement() != null ? entity.getElement().getId() : null);
        dto.setContenu(entity.getContenu());
        dto.setPolice(entity.getPolice());
        dto.setTaille(entity.getTaille());
        dto.setCouleur(entity.getCouleur());
        dto.setCouleurFond(entity.getCouleurFond());
        dto.setGras(entity.getGras());
        dto.setItalique(entity.getItalique());
        dto.setSouligne(entity.getSouligne());
        dto.setAlignement(entity.getAlignement());
        dto.setInterLigne(entity.getInterLigne());
        dto.setFormatage(entity.getFormatage());
        dto.setNombreMots(entity.compterMots());
        dto.setApercu(entity.obtenirApercu(100));
        dto.setDateCreation(entity.getDateCreation());
        dto.setDateModification(entity.getDateModification());
        return dto;
    }
}
