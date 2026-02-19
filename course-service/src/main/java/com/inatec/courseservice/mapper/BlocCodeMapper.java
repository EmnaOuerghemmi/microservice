package com.inatec.courseservice.mapper;

import com.inatec.courseservice.dto.BlocCodeDto;
import com.inatec.courseservice.entity.BlocCode;
import org.springframework.stereotype.Component;

@Component
public class BlocCodeMapper {
    public BlocCodeDto toDto(BlocCode entity) {
        BlocCodeDto dto = new BlocCodeDto();
        dto.setId(entity.getId());
        dto.setElementId(entity.getElement() != null ? entity.getElement().getId() : null);
        dto.setCode(entity.getCode());
        dto.setLangage(entity.getLangage());
        dto.setTitre(entity.getTitre());
        dto.setTheme(entity.getTheme());
        dto.setNumerotationLignes(entity.getNumerotationLignes());
        dto.setColoration(entity.getColoration());
        dto.setCopiable(entity.getCopiable());
        dto.setExecutable(entity.getExecutable());
        dto.setLignesSurlignees(entity.getLignesSurlignees());
        dto.setCommentaires(entity.getCommentaires());
        dto.setNombreLignes(entity.compterLignes());
        dto.setApercu(entity.obtenirApercu(5));
        dto.setDateCreation(entity.getDateCreation());
        dto.setDateModification(entity.getDateModification());
        return dto;
    }
}
