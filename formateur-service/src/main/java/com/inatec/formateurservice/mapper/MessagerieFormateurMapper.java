package com.inatec.formateurservice.mapper;

import com.inatec.formateurservice.client.AuthServiceClient;
import com.inatec.formateurservice.entity.MessagerieFormateur;
import com.inatec.formateurservice.dto.MessagerieFormateurDto;
import org.springframework.stereotype.Component;
import java.util.Map;

@Component
public class MessagerieFormateurMapper {
    private final AuthServiceClient authServiceClient;

    public MessagerieFormateurMapper(AuthServiceClient authServiceClient) {
        this.authServiceClient = authServiceClient;
    }

    public MessagerieFormateurDto toDto(MessagerieFormateur messagerie) {
        if (messagerie == null) return null;
        MessagerieFormateurDto dto = new MessagerieFormateurDto();
        dto.setId(messagerie.getId());
        dto.setSujet(messagerie.getSujet());
        dto.setMessage(messagerie.getMessage());
        dto.setDateEnvoi(messagerie.getDateEnvoi());
        dto.setDateLecture(messagerie.getDateLecture());
        dto.setLu(messagerie.getLu());
        dto.setPriorite(messagerie.getPriorite());
        dto.setType(messagerie.getType());
        dto.setPieceJointe(messagerie.getPieceJointe());
        dto.setArchive(messagerie.getArchive());
        if (messagerie.getFormateur() != null) {
            dto.setFormateurId(messagerie.getFormateur().getId());
            if (messagerie.getFormateur().getUtilisateurId() != null) {
                try {
                    Map<String, Object> user = authServiceClient.getUserById(messagerie.getFormateur().getUtilisateurId());
                    dto.setFormateurNom(user.get("lastName") + " " + user.get("firstName"));
                } catch (Exception e) {
                    dto.setFormateurNom("N/A");
                }
            }
        }
        if (messagerie.getDestinataireId() != null) {
            dto.setDestinataireId(messagerie.getDestinataireId());
            try {
                Map<String, Object> dest = authServiceClient.getUserById(messagerie.getDestinataireId());
                dto.setDestinataireNom(dest.get("lastName") + " " + dest.get("firstName"));
            } catch (Exception e) {
                dto.setDestinataireNom("N/A");
            }
        }
        if (messagerie.getMessageParent() != null) {
            dto.setMessageParentId(messagerie.getMessageParent().getId());
        }
        return dto;
    }
}
