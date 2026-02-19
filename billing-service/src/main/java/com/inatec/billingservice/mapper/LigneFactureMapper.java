package com.inatec.billingservice.mapper;

import com.inatec.billingservice.dto.LigneFactureDto;
import com.inatec.billingservice.entity.LigneFacture;
import org.springframework.stereotype.Component;

@Component
public class LigneFactureMapper {

    public LigneFactureDto toDto(LigneFacture ligne) {
        if (ligne == null) return null;

        LigneFactureDto dto = new LigneFactureDto();
        dto.setId(ligne.getId());
        dto.setDescription(ligne.getDescription());
        dto.setDatePrestation(ligne.getDatePrestation());
        dto.setHeures(ligne.getHeures());
        dto.setTauxHoraire(ligne.getTauxHoraire());
        dto.setMontant(ligne.getMontant());
        dto.setTypePrestation(ligne.getTypePrestation());
        dto.setReference(ligne.getReference());

        if (ligne.getFacture() != null) {
            dto.setFactureId(ligne.getFacture().getId());
            dto.setFactureNumero(ligne.getFacture().getNumeroFacture());
        }

        return dto;
    }
}
