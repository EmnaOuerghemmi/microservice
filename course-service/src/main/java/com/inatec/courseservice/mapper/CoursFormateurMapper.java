package com.inatec.courseservice.mapper;

import com.inatec.courseservice.client.FormateurServiceClient;
import com.inatec.courseservice.dto.CoursFormateurDto;
import com.inatec.courseservice.entity.CoursFormateur;
import org.springframework.stereotype.Component;

import java.util.Map;

@Component
public class CoursFormateurMapper {
    private final FormateurServiceClient formateurServiceClient;

    public CoursFormateurMapper(FormateurServiceClient formateurServiceClient) {
        this.formateurServiceClient = formateurServiceClient;
    }

    public CoursFormateurDto toDto(CoursFormateur entity) {
        CoursFormateurDto dto = new CoursFormateurDto();
        dto.setId(entity.getId());
        dto.setFormateurId(entity.getFormateurId());
        dto.setTitre(entity.getTitre());
        dto.setDescription(entity.getDescription());
        dto.setObjectifs(entity.getObjectifs());
        dto.setPrerequis(entity.getPrerequis());
        dto.setNiveau(entity.getNiveau());
        dto.setDureeTotale(entity.getDureeTotale());
        dto.setVisibilite(entity.getVisibilite());
        dto.setStatut(entity.getStatut());
        dto.setTags(entity.getTags());
        dto.setTemplate(entity.getTemplate());
        dto.setCouleurTheme(entity.getCouleurTheme());
        dto.setImageCouverture(entity.getImageCouverture());
        dto.setDateCreation(entity.getDateCreation());
        dto.setDateModification(entity.getDateModification());
        try {
            if (entity.getFormateurId() != null) {
                Map<String, Object> formateur = formateurServiceClient.getFormateurById(entity.getFormateurId());
                dto.setFormateurNom((String) formateur.get("specialite"));
            }
        } catch (Exception e) {
            dto.setFormateurNom("N/A");
        }
        return dto;
    }
}
