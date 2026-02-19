package com.inatec.billingservice.mapper;

import com.inatec.billingservice.client.FormateurServiceClient;
import com.inatec.billingservice.dto.FactureFormateurDto;
import com.inatec.billingservice.entity.FactureFormateur;
import org.springframework.stereotype.Component;

import java.util.Map;

@Component
public class FactureFormateurMapper {

    private final FormateurServiceClient formateurServiceClient;

    public FactureFormateurMapper(FormateurServiceClient formateurServiceClient) {
        this.formateurServiceClient = formateurServiceClient;
    }

    public FactureFormateurDto toDto(FactureFormateur facture) {
        if (facture == null) return null;

        FactureFormateurDto dto = new FactureFormateurDto();
        dto.setId(facture.getId());
        dto.setFormateurId(facture.getFormateurId());
        dto.setNumeroFacture(facture.getNumeroFacture());
        dto.setPeriode(facture.getPeriode());
        dto.setDateDebut(facture.getDateDebut());
        dto.setDateFin(facture.getDateFin());
        dto.setDateEmission(facture.getDateEmission());
        dto.setDateEcheance(facture.getDateEcheance());
        dto.setHeuresRealisees(facture.getHeuresRealisees());
        dto.setMontantHT(facture.getMontantHT());
        dto.setMontantTVA(facture.getMontantTVA());
        dto.setMontantTTC(facture.getMontantTTC());
        dto.setStatut(facture.getStatut());
        dto.setCommentaire(facture.getCommentaire());

        if (facture.getFormateurId() != null) {
            try {
                Map<String, Object> formateur = formateurServiceClient.getFormateurById(facture.getFormateurId());
                dto.setFormateurNom((String) formateur.get("nomFormateur"));
            } catch (Exception e) {
                dto.setFormateurNom("N/A");
            }
        }

        return dto;
    }
}
