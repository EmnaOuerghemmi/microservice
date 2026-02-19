package com.inatec.formateurservice.mapper;

import com.inatec.formateurservice.client.AuthServiceClient;
import com.inatec.formateurservice.entity.DisponibiliteFormateur;
import com.inatec.formateurservice.dto.DisponibiliteFormateurDto;
import org.springframework.stereotype.Component;
import java.util.Map;

@Component
public class DisponibiliteFormateurMapper {
    private final AuthServiceClient authServiceClient;

    public DisponibiliteFormateurMapper(AuthServiceClient authServiceClient) {
        this.authServiceClient = authServiceClient;
    }

    public DisponibiliteFormateurDto toDto(DisponibiliteFormateur disponibilite) {
        if (disponibilite == null) return null;
        DisponibiliteFormateurDto dto = new DisponibiliteFormateurDto();
        dto.setId(disponibilite.getId());
        dto.setJourSemaine(disponibilite.getJourSemaine());
        dto.setHeureDebut(disponibilite.getHeureDebut());
        dto.setHeureFin(disponibilite.getHeureFin());
        dto.setTypeDisponibilite(disponibilite.getTypeDisponibilite());
        dto.setCommentaire(disponibilite.getCommentaire());
        if (disponibilite.getFormateur() != null) {
            dto.setFormateurId(disponibilite.getFormateur().getId());
            if (disponibilite.getFormateur().getUtilisateurId() != null) {
                try {
                    Map<String, Object> user = authServiceClient.getUserById(disponibilite.getFormateur().getUtilisateurId());
                    dto.setFormateurNom(user.get("firstName") + " " + user.get("lastName"));
                } catch (Exception e) {
                    dto.setFormateurNom("N/A");
                }
            }
        }
        return dto;
    }
}
