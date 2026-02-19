package com.inatec.courseservice.service;

import com.inatec.courseservice.dto.CoursFormateurCreateDto;
import com.inatec.courseservice.dto.CoursFormateurDto;
import com.inatec.courseservice.entity.CoursFormateur;
import com.inatec.courseservice.mapper.CoursFormateurMapper;
import com.inatec.courseservice.repository.CoursFormateurRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class CoursFormateurServiceImpl implements CoursFormateurService {

    private final CoursFormateurRepository coursRepository;
    private final CoursFormateurMapper coursMapper;

    public CoursFormateurServiceImpl(CoursFormateurRepository coursRepository,
                                    CoursFormateurMapper coursMapper) {
        this.coursRepository = coursRepository;
        this.coursMapper = coursMapper;
    }

    @Override
    public List<CoursFormateurDto> getAllCours() {
        return coursRepository.findAll().stream()
                .map(coursMapper::toDto)
                .collect(Collectors.toList());
    }

    @Override
    public CoursFormateurDto getCoursById(Long id) {
        CoursFormateur cours = coursRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Cours non trouvé avec l'id: " + id));
        return coursMapper.toDto(cours);
    }

    @Override
    public List<CoursFormateurDto> getCoursByFormateur(Long formateurId) {
        return coursRepository.findByFormateurId(formateurId).stream()
                .map(coursMapper::toDto)
                .collect(Collectors.toList());
    }

    @Override
    public List<CoursFormateurDto> getCoursByNiveau(String niveau) {
        return coursRepository.findByNiveau(niveau).stream()
                .map(coursMapper::toDto)
                .collect(Collectors.toList());
    }

    @Override
    public List<CoursFormateurDto> getCoursByStatut(String statut) {
        return coursRepository.findByStatut(statut).stream()
                .map(coursMapper::toDto)
                .collect(Collectors.toList());
    }

    @Override
    public CoursFormateurDto createCours(CoursFormateurCreateDto createDto) {
        CoursFormateur cours = new CoursFormateur();
        cours.setTitre(createDto.getTitre());
        cours.setDescription(createDto.getDescription());
        cours.setObjectifs(createDto.getObjectifs());
        cours.setPrerequis(createDto.getPrerequis());
        cours.setNiveau(createDto.getNiveau());
        cours.setDureeTotale(createDto.getDureeTotale());
        cours.setVisibilite(createDto.getVisibilite());
        cours.setStatut(createDto.getStatut());
        cours.setTags(createDto.getTags());
        cours.setTemplate(createDto.getTemplate());
        cours.setCouleurTheme(createDto.getCouleurTheme());
        cours.setImageCouverture(createDto.getImageCouverture());
        cours.setFormateurId(createDto.getFormateurId());

        CoursFormateur saved = coursRepository.save(cours);
        return coursMapper.toDto(saved);
    }

    @Override
    public CoursFormateurDto updateCours(Long id, CoursFormateurCreateDto updateDto) {
        CoursFormateur cours = coursRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Cours non trouvé avec l'id: " + id));

        cours.setTitre(updateDto.getTitre());
        cours.setDescription(updateDto.getDescription());
        cours.setObjectifs(updateDto.getObjectifs());
        cours.setPrerequis(updateDto.getPrerequis());
        cours.setNiveau(updateDto.getNiveau());
        cours.setDureeTotale(updateDto.getDureeTotale());
        cours.setVisibilite(updateDto.getVisibilite());
        cours.setStatut(updateDto.getStatut());
        cours.setTags(updateDto.getTags());
        cours.setTemplate(updateDto.getTemplate());
        cours.setCouleurTheme(updateDto.getCouleurTheme());
        cours.setImageCouverture(updateDto.getImageCouverture());
        cours.setFormateurId(updateDto.getFormateurId());

        CoursFormateur updated = coursRepository.save(cours);
        return coursMapper.toDto(updated);
    }

    @Override
    public void deleteCours(Long id) {
        coursRepository.deleteById(id);
    }

    @Override
    public CoursFormateurDto publierCours(Long id) {
        CoursFormateur cours = coursRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Cours non trouvé"));
        cours.setStatut("Publié");
        CoursFormateur updated = coursRepository.save(cours);
        return coursMapper.toDto(updated);
    }

    @Override
    public CoursFormateurDto archiverCours(Long id) {
        CoursFormateur cours = coursRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Cours non trouvé"));
        cours.setStatut("Archivé");
        CoursFormateur updated = coursRepository.save(cours);
        return coursMapper.toDto(updated);
    }

    @Override
    public CoursFormateurDto dupliquerCours(Long id) {
        CoursFormateur original = coursRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Cours non trouvé"));

        CoursFormateur copie = new CoursFormateur();
        copie.setFormateurId(original.getFormateurId());
        copie.setTitre(original.getTitre() + " (Copie)");
        copie.setDescription(original.getDescription());
        copie.setObjectifs(original.getObjectifs());
        copie.setPrerequis(original.getPrerequis());
        copie.setNiveau(original.getNiveau());
        copie.setDureeTotale(original.getDureeTotale());
        copie.setVisibilite("Privé");
        copie.setStatut("Brouillon");
        copie.setTags(original.getTags());
        copie.setTemplate(original.getTemplate());
        copie.setCouleurTheme(original.getCouleurTheme());

        CoursFormateur saved = coursRepository.save(copie);
        return coursMapper.toDto(saved);
    }
}
