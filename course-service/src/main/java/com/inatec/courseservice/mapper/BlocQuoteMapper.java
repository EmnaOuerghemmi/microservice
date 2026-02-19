package com.inatec.courseservice.mapper;

import com.inatec.courseservice.dto.BlocQuoteDto;
import com.inatec.courseservice.entity.BlocQuote;
import org.springframework.stereotype.Component;

@Component
public class BlocQuoteMapper {
    public BlocQuoteDto toDto(BlocQuote entity) {
        BlocQuoteDto dto = new BlocQuoteDto();
        dto.setId(entity.getId());
        dto.setElementId(entity.getElement() != null ? entity.getElement().getId() : null);
        dto.setCitation(entity.getCitation());
        dto.setAuteur(entity.getAuteur());
        dto.setSource(entity.getSource());
        dto.setStyle(entity.getStyle());
        dto.setCouleur(entity.getCouleur());
        dto.setIcone(entity.getIcone());
        dto.setAlignement(entity.getAlignement());
        dto.setTaille(entity.getTaille());
        dto.setItalique(entity.getItalique());
        dto.setCitationComplete(entity.obtenirCitationComplete());
        dto.setDateCreation(entity.getDateCreation());
        dto.setDateModification(entity.getDateModification());
        return dto;
    }
}
