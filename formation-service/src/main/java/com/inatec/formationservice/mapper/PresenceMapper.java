package com.inatec.formationservice.mapper;

import com.inatec.formationservice.client.AuthServiceClient;
import com.inatec.formationservice.dto.PresenceDto;
import com.inatec.formationservice.dto.UserDto;
import com.inatec.formationservice.entity.Presence;
import org.springframework.stereotype.Component;

@Component
public class PresenceMapper {
    private final AuthServiceClient authServiceClient;
    public PresenceMapper(AuthServiceClient authServiceClient) {
        this.authServiceClient = authServiceClient;
    }
    public PresenceDto toDto(Presence presence) {
        if (presence == null) return null;
        PresenceDto dto = new PresenceDto();
        dto.setId(presence.getId());
        dto.setDate(presence.getDate());
        dto.setStatut(presence.getStatut());
        dto.setRemarque(presence.getRemarque());
        dto.setHeureArrivee(presence.getHeureArrivee());
        dto.setHeureDepart(presence.getHeureDepart());
        dto.setDateCreation(presence.getDateCreation());
        dto.setParticipantId(presence.getParticipantId());
        if (presence.getParticipantId() != null) {
            try {
                UserDto user = authServiceClient.getUserById(presence.getParticipantId());
                dto.setParticipantNom(user.getFirstName() + " " + user.getLastName());
            } catch (Exception e) {
                dto.setParticipantNom("N/A");
            }
        }
        if (presence.getSession() != null) {
            dto.setSessionId(presence.getSession().getId());
            if (presence.getSession().getFormation() != null) {
                dto.setSessionFormationTitre(presence.getSession().getFormation().getTitre());
            }
        }
        return dto;
    }
}
