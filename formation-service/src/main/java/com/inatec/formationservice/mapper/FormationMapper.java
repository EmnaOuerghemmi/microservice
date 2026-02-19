package com.inatec.formationservice.mapper;

import com.inatec.formationservice.client.AuthServiceClient;
import com.inatec.formationservice.dto.FormationDto;
import com.inatec.formationservice.dto.UserDto;
import com.inatec.formationservice.entity.Formation;
import org.springframework.stereotype.Component;

@Component
public class FormationMapper {
    private final AuthServiceClient authServiceClient;
    public FormationMapper(AuthServiceClient authServiceClient) {
        this.authServiceClient = authServiceClient;
    }
    public FormationDto toDto(Formation formation) {
        if (formation == null) return null;
        FormationDto dto = new FormationDto();
        dto.setId(formation.getId());
        dto.setTitre(formation.getTitre());
        dto.setDescription(formation.getDescription());
        dto.setDuree(formation.getDuree());
        dto.setNiveau(formation.getNiveau());
        dto.setPrix(formation.getPrix());
        dto.setNombrePlaces(formation.getNombrePlaces());
        dto.setDateCreation(formation.getDateCreation());
        dto.setFormateurId(formation.getFormateurId());
        if (formation.getFormateurId() != null) {
            try {
                UserDto user = authServiceClient.getUserById(formation.getFormateurId());
                dto.setFormateurNom(user.getFirstName() + " " + user.getLastName());
            } catch (Exception e) {
                dto.setFormateurNom("N/A");
            }
        }
        return dto;
    }
}
