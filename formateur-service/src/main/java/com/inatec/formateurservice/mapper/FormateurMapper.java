package com.inatec.formateurservice.mapper;

import com.inatec.formateurservice.client.AuthServiceClient;
import com.inatec.formateurservice.entity.Formateur;
import com.inatec.formateurservice.dto.FormateurDto;
import org.springframework.stereotype.Component;
import java.util.Map;

@Component
public class FormateurMapper {
    private final AuthServiceClient authServiceClient;

    public FormateurMapper(AuthServiceClient authServiceClient) {
        this.authServiceClient = authServiceClient;
    }

    public FormateurDto toDto(Formateur formateur) {
        if (formateur == null) return null;
        FormateurDto dto = new FormateurDto();
        dto.setId(formateur.getId());
        dto.setUtilisateurId(formateur.getUtilisateurId());
        dto.setSpecialite(formateur.getSpecialite());
        dto.setNiveauExpertise(formateur.getNiveauExpertise());
        dto.setTarifHoraire(formateur.getTarifHoraire());
        dto.setTypeContrat(formateur.getTypeContrat());
        dto.setDateEmbauche(formateur.getDateEmbauche());
        dto.setStatut(formateur.getStatut());
        dto.setBio(formateur.getBio());
        dto.setCvPath(formateur.getCvPath());
        dto.setPreferencesEditeur(formateur.getPreferencesEditeur());
        if (formateur.getUtilisateurId() != null) {
            try {
                Map<String, Object> user = authServiceClient.getUserById(formateur.getUtilisateurId());
                dto.setUtilisateurNom(user.get("firstName") + " " + user.get("lastName"));
            } catch (Exception e) {
                dto.setUtilisateurNom("N/A");
            }
        }
        return dto;
    }
}
