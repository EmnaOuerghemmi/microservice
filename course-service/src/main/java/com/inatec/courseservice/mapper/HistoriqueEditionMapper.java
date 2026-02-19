package com.inatec.courseservice.mapper;

import com.inatec.courseservice.client.AuthServiceClient;
import com.inatec.courseservice.dto.HistoriqueEditionDto;
import com.inatec.courseservice.entity.HistoriqueEdition;
import org.springframework.stereotype.Component;

import java.util.Map;

@Component
public class HistoriqueEditionMapper {
    private final AuthServiceClient authServiceClient;

    public HistoriqueEditionMapper(AuthServiceClient authServiceClient) {
        this.authServiceClient = authServiceClient;
    }

    public HistoriqueEditionDto toDto(HistoriqueEdition entity) {
        HistoriqueEditionDto dto = new HistoriqueEditionDto();
        dto.setId(entity.getId());
        dto.setCoursId(entity.getCours() != null ? entity.getCours().getId() : null);
        dto.setCoursTitre(entity.getCours() != null ? entity.getCours().getTitre() : null);
        dto.setUtilisateurId(entity.getUtilisateurId());
        dto.setAction(entity.getAction());
        dto.setEntityType(entity.getEntityType());
        dto.setEntityId(entity.getEntityId());
        dto.setAncienneValeur(entity.getAncienneValeur());
        dto.setNouvelleValeur(entity.getNouvelleValeur());
        dto.setDescription(entity.getDescription());
        dto.setVersion(entity.getVersion());
        dto.setResume(entity.genererResume());
        dto.setRecent(entity.estRecent());
        dto.setDateAction(entity.getDateAction());
        try {
            if (entity.getUtilisateurId() != null) {
                Map<String, Object> user = authServiceClient.getUserById(entity.getUtilisateurId());
                dto.setUtilisateurNom((String) user.get("lastName"));
            }
        } catch (Exception e) {
            dto.setUtilisateurNom("N/A");
        }
        return dto;
    }
}
