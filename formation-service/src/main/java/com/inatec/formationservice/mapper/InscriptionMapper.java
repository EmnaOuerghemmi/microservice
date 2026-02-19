package com.inatec.formationservice.mapper;

import com.inatec.formationservice.client.AuthServiceClient;
import com.inatec.formationservice.dto.InscriptionDto;
import com.inatec.formationservice.dto.UserDto;
import com.inatec.formationservice.entity.Inscription;
import org.springframework.stereotype.Component;

@Component
public class InscriptionMapper {
    private final AuthServiceClient authServiceClient;
    public InscriptionMapper(AuthServiceClient authServiceClient) {
        this.authServiceClient = authServiceClient;
    }
    public InscriptionDto toDto(Inscription inscription) {
        if (inscription == null) return null;
        InscriptionDto dto = new InscriptionDto();
        dto.setId(inscription.getId());
        dto.setDateInscription(inscription.getDateInscription());
        dto.setStatut(inscription.getStatut());
        dto.setDateConfirmation(inscription.getDateConfirmation());
        dto.setCommentaire(inscription.getCommentaire());
        dto.setParticipantId(inscription.getParticipantId());
        if (inscription.getParticipantId() != null) {
            try {
                UserDto user = authServiceClient.getUserById(inscription.getParticipantId());
                dto.setParticipantNom(user.getFirstName() + " " + user.getLastName());
                dto.setParticipantEmail(user.getEmail());
            } catch (Exception e) {
                dto.setParticipantNom("N/A");
            }
        }
        if (inscription.getSession() != null) {
            dto.setSessionId(inscription.getSession().getId());
            dto.setSessionDateDebut(inscription.getSession().getDateDebut());
            if (inscription.getSession().getFormation() != null) {
                dto.setSessionFormationTitre(inscription.getSession().getFormation().getTitre());
            }
        }
        return dto;
    }
}
