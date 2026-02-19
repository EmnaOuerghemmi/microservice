package com.inatec.formateurservice.mapper;

import com.inatec.formateurservice.entity.EvenementCalendrier;
import com.inatec.formateurservice.dto.EvenementCalendrierDto;
import org.springframework.stereotype.Component;

@Component
public class EvenementCalendrierMapper {

    public EvenementCalendrierDto toDto(EvenementCalendrier evenement) {
        if (evenement == null) return null;
        EvenementCalendrierDto dto = new EvenementCalendrierDto();
        dto.setId(evenement.getId());
        dto.setTitre(evenement.getTitre());
        dto.setDescription(evenement.getDescription());
        dto.setDateDebut(evenement.getDateDebut());
        dto.setDateFin(evenement.getDateFin());
        dto.setDureeMinutes(evenement.calculerDureeMinutes());
        dto.setType(evenement.getType());
        dto.setLieu(evenement.getLieu());
        dto.setLienVisio(evenement.getLienVisio());
        dto.setParticipants(evenement.getParticipants());
        dto.setCouleur(evenement.getCouleur());
        dto.setJourneeComplete(evenement.getJourneeComplete());
        dto.setRecurrent(evenement.getRecurrent());
        dto.setRecurrence(evenement.getRecurrence());
        dto.setRappelMinutes(evenement.getRappelMinutes());
        dto.setStatut(evenement.getStatut());
        dto.setEnCours(evenement.estEnCours());
        dto.setNotes(evenement.getNotes());
        dto.setDateCreation(evenement.getDateCreation());
        dto.setDateModification(evenement.getDateModification());
        if (evenement.getCalendrier() != null) {
            dto.setCalendrierId(evenement.getCalendrier().getId());
            dto.setCalendarierNom(evenement.getCalendrier().getNom());
        }
        return dto;
    }
}
