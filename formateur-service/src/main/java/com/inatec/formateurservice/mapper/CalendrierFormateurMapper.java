package com.inatec.formateurservice.mapper;

import com.inatec.formateurservice.client.AuthServiceClient;
import com.inatec.formateurservice.entity.CalendrierFormateur;
import com.inatec.formateurservice.dto.CalendrierFormateurDto;
import org.springframework.stereotype.Component;
import java.util.Map;

@Component
public class CalendrierFormateurMapper {
    private final AuthServiceClient authServiceClient;

    public CalendrierFormateurMapper(AuthServiceClient authServiceClient) {
        this.authServiceClient = authServiceClient;
    }

    public CalendrierFormateurDto toDto(CalendrierFormateur calendrier) {
        if (calendrier == null) return null;
        CalendrierFormateurDto dto = new CalendrierFormateurDto();
        dto.setId(calendrier.getId());
        dto.setNom(calendrier.getNom());
        dto.setDescription(calendrier.getDescription());
        dto.setType(calendrier.getType());
        dto.setCouleur(calendrier.getCouleur());
        dto.setPreferences(calendrier.getPreferences());
        dto.setPartage(calendrier.getPartage());
        dto.setNotificationsActives(calendrier.getNotificationsActives());
        dto.setNombreEvenements(calendrier.compterEvenements());
        dto.setDateCreation(calendrier.getDateCreation());
        if (calendrier.getFormateur() != null) {
            dto.setFormateurId(calendrier.getFormateur().getId());
            if (calendrier.getFormateur().getUtilisateurId() != null) {
                try {
                    Map<String, Object> user = authServiceClient.getUserById(calendrier.getFormateur().getUtilisateurId());
                    dto.setFormateurNom(user.get("lastName") + " " + user.get("firstName"));
                } catch (Exception e) {
                    dto.setFormateurNom("N/A");
                }
            }
        }
        return dto;
    }
}
