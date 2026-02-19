package com.inatec.courseservice.mapper;

import com.inatec.courseservice.dto.SupportCoursDto;
import com.inatec.courseservice.entity.SupportCours;
import org.springframework.stereotype.Component;

@Component
public class SupportCoursMapper {
    public SupportCoursDto toDto(SupportCours entity) {
        SupportCoursDto dto = new SupportCoursDto();
        dto.setId(entity.getId());
        dto.setCoursId(entity.getCours() != null ? entity.getCours().getId() : null);
        dto.setCoursTitre(entity.getCours() != null ? entity.getCours().getTitre() : null);
        dto.setTitre(entity.getTitre());
        dto.setContenu(entity.getContenu());
        dto.setTypeSupport(entity.getTypeSupport());
        dto.setUrlFichier(entity.getUrlFichier());
        dto.setFormat(entity.getFormat());
        dto.setTailleFichier(entity.getTailleFichier());
        dto.setTailleFormatee(entity.obtenirTailleFormatee());
        dto.setVersion(entity.getVersion());
        dto.setDatePublication(entity.getDatePublication());
        dto.setDateModification(entity.getDateModification());
        dto.setInteractif(entity.getInteractif());
        dto.setTelecharable(entity.getTelecharable());
        dto.setDescription(entity.getDescription());
        dto.setOrdre(entity.getOrdre());
        dto.setDateCreation(entity.getDateCreation());
        return dto;
    }
}
