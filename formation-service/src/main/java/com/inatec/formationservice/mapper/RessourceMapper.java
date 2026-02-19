package com.inatec.formationservice.mapper;

import com.inatec.formationservice.client.AuthServiceClient;
import com.inatec.formationservice.dto.RessourceDto;
import com.inatec.formationservice.dto.UserDto;
import com.inatec.formationservice.entity.Ressource;
import org.springframework.stereotype.Component;

@Component
public class RessourceMapper {
    private final AuthServiceClient authServiceClient;
    public RessourceMapper(AuthServiceClient authServiceClient) {
        this.authServiceClient = authServiceClient;
    }
    public RessourceDto toDto(Ressource ressource) {
        if (ressource == null) return null;
        RessourceDto dto = new RessourceDto();
        dto.setId(ressource.getId());
        dto.setTitre(ressource.getTitre());
        dto.setDescription(ressource.getDescription());
        dto.setType(ressource.getType());
        dto.setUrl(ressource.getUrl());
        dto.setCheminFichier(ressource.getCheminFichier());
        dto.setTaille(ressource.getTaille());
        dto.setDateCreation(ressource.getDateCreation());
        dto.setDateModification(ressource.getDateModification());
        if (ressource.getModule() != null) {
            dto.setModuleId(ressource.getModule().getId());
            dto.setModuleTitre(ressource.getModule().getTitre());
        }
        dto.setAuteurId(ressource.getAuteurId());
        if (ressource.getAuteurId() != null) {
            try {
                UserDto user = authServiceClient.getUserById(ressource.getAuteurId());
                dto.setAuteurNom(user.getFirstName() + " " + user.getLastName());
            } catch (Exception e) {
                dto.setAuteurNom("N/A");
            }
        }
        return dto;
    }
}
