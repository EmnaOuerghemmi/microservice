package com.inatec.courseservice.service;

import com.inatec.courseservice.dto.HistoriqueEditionCreateDto;
import com.inatec.courseservice.dto.HistoriqueEditionDto;
import com.inatec.courseservice.entity.CoursFormateur;
import com.inatec.courseservice.entity.HistoriqueEdition;
import com.inatec.courseservice.mapper.HistoriqueEditionMapper;
import com.inatec.courseservice.repository.CoursFormateurRepository;
import com.inatec.courseservice.repository.HistoriqueEditionRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class HistoriqueEditionServiceImpl implements HistoriqueEditionService {

    private final HistoriqueEditionRepository historiqueRepository;
    private final CoursFormateurRepository coursRepository;
    private final HistoriqueEditionMapper historiqueMapper;

    public HistoriqueEditionServiceImpl(HistoriqueEditionRepository historiqueRepository,
                                       CoursFormateurRepository coursRepository,
                                       HistoriqueEditionMapper historiqueMapper) {
        this.historiqueRepository = historiqueRepository;
        this.coursRepository = coursRepository;
        this.historiqueMapper = historiqueMapper;
    }

    @Override
    public List<HistoriqueEditionDto> getAllHistoriques() {
        return historiqueRepository.findAll().stream()
                .map(historiqueMapper::toDto)
                .collect(Collectors.toList());
    }

    @Override
    public HistoriqueEditionDto getHistoriqueById(Long id) {
        HistoriqueEdition historique = historiqueRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Historique non trouvé avec l'id: " + id));
        return historiqueMapper.toDto(historique);
    }

    @Override
    public List<HistoriqueEditionDto> getHistoriquesByCours(Long coursId) {
        return historiqueRepository.findByCoursIdOrderByDateActionDesc(coursId).stream()
                .map(historiqueMapper::toDto)
                .collect(Collectors.toList());
    }

    @Override
    public List<HistoriqueEditionDto> getHistoriquesByUtilisateur(Long utilisateurId) {
        return historiqueRepository.findByUtilisateurIdOrderByDateActionDesc(utilisateurId).stream()
                .map(historiqueMapper::toDto)
                .collect(Collectors.toList());
    }

    @Override
    public List<HistoriqueEditionDto> getHistoriquesRecents() {
        LocalDateTime il_y_a_24h = LocalDateTime.now().minusHours(24);
        return historiqueRepository.findByDateActionAfter(il_y_a_24h).stream()
                .map(historiqueMapper::toDto)
                .collect(Collectors.toList());
    }

    @Override
    public HistoriqueEditionDto createHistorique(HistoriqueEditionCreateDto createDto) {
        HistoriqueEdition historique = new HistoriqueEdition();
        historique.setAction(createDto.getAction());
        historique.setEntityType(createDto.getEntityType());
        historique.setEntityId(createDto.getEntityId());
        historique.setAncienneValeur(createDto.getAncienneValeur());
        historique.setNouvelleValeur(createDto.getNouvelleValeur());
        historique.setDescription(createDto.getDescription());
        historique.setVersion(createDto.getVersion());
        historique.setUtilisateurId(createDto.getUtilisateurId());

        if (createDto.getCoursId() != null) {
            CoursFormateur cours = coursRepository.findById(createDto.getCoursId())
                    .orElseThrow(() -> new RuntimeException("Cours non trouvé"));
            historique.setCours(cours);
        }

        HistoriqueEdition saved = historiqueRepository.save(historique);
        return historiqueMapper.toDto(saved);
    }

    @Override
    public void deleteHistorique(Long id) {
        historiqueRepository.deleteById(id);
    }
}
