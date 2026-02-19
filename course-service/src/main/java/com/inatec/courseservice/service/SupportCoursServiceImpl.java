package com.inatec.courseservice.service;

import com.inatec.courseservice.dto.SupportCoursCreateDto;
import com.inatec.courseservice.dto.SupportCoursDto;
import com.inatec.courseservice.entity.CoursFormateur;
import com.inatec.courseservice.entity.SupportCours;
import com.inatec.courseservice.mapper.SupportCoursMapper;
import com.inatec.courseservice.repository.CoursFormateurRepository;
import com.inatec.courseservice.repository.SupportCoursRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class SupportCoursServiceImpl implements SupportCoursService {

    private final SupportCoursRepository supportRepository;
    private final CoursFormateurRepository coursRepository;
    private final SupportCoursMapper supportMapper;

    public SupportCoursServiceImpl(SupportCoursRepository supportRepository,
                                  CoursFormateurRepository coursRepository,
                                  SupportCoursMapper supportMapper) {
        this.supportRepository = supportRepository;
        this.coursRepository = coursRepository;
        this.supportMapper = supportMapper;
    }

    @Override
    public List<SupportCoursDto> getAllSupports() {
        return supportRepository.findAll().stream()
                .map(supportMapper::toDto)
                .collect(Collectors.toList());
    }

    @Override
    public SupportCoursDto getSupportById(Long id) {
        SupportCours support = supportRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Support non trouvé avec l'id: " + id));
        return supportMapper.toDto(support);
    }

    @Override
    public List<SupportCoursDto> getSupportsByCours(Long coursId) {
        return supportRepository.findByCoursIdOrderByOrdreAsc(coursId).stream()
                .map(supportMapper::toDto)
                .collect(Collectors.toList());
    }

    @Override
    public List<SupportCoursDto> getSupportsByType(String typeSupport) {
        return supportRepository.findByTypeSupport(typeSupport).stream()
                .map(supportMapper::toDto)
                .collect(Collectors.toList());
    }

    @Override
    public List<SupportCoursDto> getSupportsInteractifs() {
        return supportRepository.findByInteractif(true).stream()
                .map(supportMapper::toDto)
                .collect(Collectors.toList());
    }

    @Override
    public SupportCoursDto createSupport(SupportCoursCreateDto createDto) {
        SupportCours support = new SupportCours();
        support.setTitre(createDto.getTitre());
        support.setContenu(createDto.getContenu());
        support.setTypeSupport(createDto.getTypeSupport());
        support.setUrlFichier(createDto.getUrlFichier());
        support.setFormat(createDto.getFormat());
        support.setTailleFichier(createDto.getTailleFichier());
        support.setVersion(createDto.getVersion());
        support.setDatePublication(createDto.getDatePublication());
        support.setInteractif(createDto.getInteractif());
        support.setTelecharable(createDto.getTelecharable());
        support.setDescription(createDto.getDescription());
        support.setOrdre(createDto.getOrdre());

        if (createDto.getCoursId() != null) {
            CoursFormateur cours = coursRepository.findById(createDto.getCoursId())
                    .orElseThrow(() -> new RuntimeException("Cours non trouvé"));
            support.setCours(cours);
        }

        SupportCours saved = supportRepository.save(support);
        return supportMapper.toDto(saved);
    }

    @Override
    public SupportCoursDto updateSupport(Long id, SupportCoursCreateDto updateDto) {
        SupportCours support = supportRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Support non trouvé avec l'id: " + id));

        support.setTitre(updateDto.getTitre());
        support.setContenu(updateDto.getContenu());
        support.setTypeSupport(updateDto.getTypeSupport());
        support.setUrlFichier(updateDto.getUrlFichier());
        support.setFormat(updateDto.getFormat());
        support.setTailleFichier(updateDto.getTailleFichier());
        support.setVersion(updateDto.getVersion());
        support.setDatePublication(updateDto.getDatePublication());
        support.setInteractif(updateDto.getInteractif());
        support.setTelecharable(updateDto.getTelecharable());
        support.setDescription(updateDto.getDescription());
        support.setOrdre(updateDto.getOrdre());

        if (updateDto.getCoursId() != null) {
            CoursFormateur cours = coursRepository.findById(updateDto.getCoursId())
                    .orElseThrow(() -> new RuntimeException("Cours non trouvé"));
            support.setCours(cours);
        }

        SupportCours updated = supportRepository.save(support);
        return supportMapper.toDto(updated);
    }

    @Override
    public void deleteSupport(Long id) {
        supportRepository.deleteById(id);
    }
}
