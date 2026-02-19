package com.inatec.formationservice.mapper;

import com.inatec.formationservice.client.AuthServiceClient;
import com.inatec.formationservice.dto.SessionFormationDto;
import com.inatec.formationservice.dto.UserDto;
import com.inatec.formationservice.entity.SessionFormation;
import org.springframework.stereotype.Component;

@Component
public class SessionFormationMapper {
    private final AuthServiceClient authServiceClient;
    public SessionFormationMapper(AuthServiceClient authServiceClient) {
        this.authServiceClient = authServiceClient;
    }
    public SessionFormationDto toDto(SessionFormation session) {
        if (session == null) return null;
        SessionFormationDto dto = new SessionFormationDto();
        dto.setId(session.getId());
        dto.setDateDebut(session.getDateDebut());
        dto.setDateFin(session.getDateFin());
        dto.setLieu(session.getLieu());
        dto.setNombrePlacesDisponibles(session.getNombrePlacesDisponibles());
        dto.setStatut(session.getStatut());
        dto.setDateCreation(session.getDateCreation());
        if (session.getFormation() != null) {
            dto.setFormationId(session.getFormation().getId());
            dto.setFormationTitre(session.getFormation().getTitre());
        }
        dto.setFormateurId(session.getFormateurId());
        if (session.getFormateurId() != null) {
            try {
                UserDto user = authServiceClient.getUserById(session.getFormateurId());
                dto.setFormateurNom(user.getFirstName() + " " + user.getLastName());
            } catch (Exception e) {
                dto.setFormateurNom("N/A");
            }
        }
        return dto;
    }
}
