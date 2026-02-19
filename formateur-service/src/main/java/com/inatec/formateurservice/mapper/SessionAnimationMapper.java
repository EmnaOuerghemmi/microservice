package com.inatec.formateurservice.mapper;

import com.inatec.formateurservice.client.AuthServiceClient;
import com.inatec.formateurservice.client.CourseServiceClient;
import com.inatec.formateurservice.entity.SessionAnimation;
import com.inatec.formateurservice.dto.SessionAnimationDto;
import org.springframework.stereotype.Component;
import java.util.Map;

@Component
public class SessionAnimationMapper {
    private final AuthServiceClient authServiceClient;
    private final CourseServiceClient courseServiceClient;

    public SessionAnimationMapper(AuthServiceClient authServiceClient, CourseServiceClient courseServiceClient) {
        this.authServiceClient = authServiceClient;
        this.courseServiceClient = courseServiceClient;
    }

    public SessionAnimationDto toDto(SessionAnimation session) {
        if (session == null) return null;
        SessionAnimationDto dto = new SessionAnimationDto();
        dto.setId(session.getId());
        dto.setDateSession(session.getDateSession());
        dto.setHeureDebut(session.getHeureDebut());
        dto.setHeureFin(session.getHeureFin());
        dto.setNombreHeures(session.getNombreHeures());
        dto.setTypeSession(session.getTypeSession());
        dto.setSalle(session.getSalle());
        dto.setLienVisio(session.getLienVisio());
        dto.setParticipants(session.getParticipants());
        dto.setNombreParticipants(session.getNombreParticipants());
        dto.setStatut(session.getStatut());
        dto.setCommentaire(session.getCommentaire());
        dto.setCompteRendu(session.getCompteRendu());
        if (session.getFormateur() != null) {
            dto.setFormateurId(session.getFormateur().getId());
            if (session.getFormateur().getUtilisateurId() != null) {
                try {
                    Map<String, Object> user = authServiceClient.getUserById(session.getFormateur().getUtilisateurId());
                    dto.setFormateurNom(user.get("lastName") + " " + user.get("firstName"));
                } catch (Exception e) {
                    dto.setFormateurNom("N/A");
                }
            }
        }
        if (session.getModuleId() != null) {
            dto.setModuleId(session.getModuleId());
            try {
                Map<String, Object> module = courseServiceClient.getModuleById(session.getModuleId());
                dto.setModuleTitre((String) module.get("titre"));
            } catch (Exception e) {
                dto.setModuleTitre("N/A");
            }
        }
        return dto;
    }
}
