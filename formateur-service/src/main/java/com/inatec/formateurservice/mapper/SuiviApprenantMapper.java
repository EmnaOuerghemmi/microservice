package com.inatec.formateurservice.mapper;

import com.inatec.formateurservice.client.AuthServiceClient;
import com.inatec.formateurservice.entity.SuiviApprenant;
import com.inatec.formateurservice.dto.SuiviApprenantDto;
import org.springframework.stereotype.Component;
import java.util.Map;

@Component
public class SuiviApprenantMapper {
    private final AuthServiceClient authServiceClient;

    public SuiviApprenantMapper(AuthServiceClient authServiceClient) {
        this.authServiceClient = authServiceClient;
    }

    public SuiviApprenantDto toDto(SuiviApprenant suivi) {
        if (suivi == null) return null;
        SuiviApprenantDto dto = new SuiviApprenantDto();
        dto.setId(suivi.getId());
        dto.setApprenantId(suivi.getApprenantId());
        dto.setApprenantNom(suivi.getApprenantNom());
        dto.setDateSuivi(suivi.getDateSuivi());
        dto.setDateEntretien(suivi.getDateEntretien());
        dto.setTypeEntretien(suivi.getTypeEntretien());
        dto.setObjectifs(suivi.getObjectifs());
        dto.setProgression(suivi.getProgression());
        dto.setDifficultes(suivi.getDifficultes());
        dto.setRecommandations(suivi.getRecommandations());
        dto.setProchaineAction(suivi.getProchaineAction());
        dto.setDateProchainSuivi(suivi.getDateProchainSuivi());
        dto.setStatut(suivi.getStatut());
        dto.setCommentaire(suivi.getCommentaire());
        if (suivi.getFormateur() != null) {
            dto.setFormateurId(suivi.getFormateur().getId());
            if (suivi.getFormateur().getUtilisateurId() != null) {
                try {
                    Map<String, Object> user = authServiceClient.getUserById(suivi.getFormateur().getUtilisateurId());
                    dto.setFormateurNom(user.get("lastName") + " " + user.get("firstName"));
                } catch (Exception e) {
                    dto.setFormateurNom("N/A");
                }
            }
        }
        return dto;
    }
}
