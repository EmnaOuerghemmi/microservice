package com.inatec.formationservice.service;
import com.inatec.formationservice.dto.InscriptionCreateDto;
import com.inatec.formationservice.dto.InscriptionDto;
import java.util.List;
public interface InscriptionService {
    List<InscriptionDto> getAllInscriptions();
    InscriptionDto getInscriptionById(Long id);
    List<InscriptionDto> getInscriptionsByParticipant(Long participantId);
    List<InscriptionDto> getInscriptionsBySession(Long sessionId);
    List<InscriptionDto> getInscriptionsByStatut(String statut);
    InscriptionDto createInscription(InscriptionCreateDto createDto);
    InscriptionDto updateInscription(Long id, InscriptionCreateDto updateDto);
    InscriptionDto confirmInscription(Long id);
    void deleteInscription(Long id);
}
