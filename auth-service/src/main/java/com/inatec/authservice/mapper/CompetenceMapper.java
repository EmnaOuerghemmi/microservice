package com.inatec.authservice.mapper;

import com.inatec.authservice.entity.Competence;
import com.inatec.authservice.dto.CompetenceDto;
import org.springframework.stereotype.Component;

@Component
public class CompetenceMapper {
    public CompetenceDto toDto(Competence competence) {
        if (competence == null) return null;
        CompetenceDto dto = new CompetenceDto();
        dto.setId(competence.getId());
        dto.setNom(competence.getNom());
        dto.setDescription(competence.getDescription());
        dto.setNiveau(competence.getNiveau());
        dto.setDomaine(competence.getDomaine());
        dto.setDateCreation(competence.getDateCreation());
        return dto;
    }
}
