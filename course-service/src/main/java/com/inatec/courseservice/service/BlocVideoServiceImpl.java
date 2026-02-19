package com.inatec.courseservice.service;

import com.inatec.courseservice.dto.BlocVideoCreateDto;
import com.inatec.courseservice.dto.BlocVideoDto;
import com.inatec.courseservice.entity.BlocVideo;
import com.inatec.courseservice.entity.ElementCours;
import com.inatec.courseservice.mapper.BlocVideoMapper;
import com.inatec.courseservice.repository.BlocVideoRepository;
import com.inatec.courseservice.repository.ElementCoursRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class BlocVideoServiceImpl implements BlocVideoService {

    private final BlocVideoRepository blocRepository;
    private final ElementCoursRepository elementRepository;
    private final BlocVideoMapper blocMapper;

    public BlocVideoServiceImpl(BlocVideoRepository blocRepository,
                               ElementCoursRepository elementRepository,
                               BlocVideoMapper blocMapper) {
        this.blocRepository = blocRepository;
        this.elementRepository = elementRepository;
        this.blocMapper = blocMapper;
    }

    @Override
    public List<BlocVideoDto> getAllBlocs() {
        return blocRepository.findAll().stream()
                .map(blocMapper::toDto)
                .collect(Collectors.toList());
    }

    @Override
    public BlocVideoDto getBlocById(Long id) {
        BlocVideo bloc = blocRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Bloc vidéo non trouvé avec l'id: " + id));
        return blocMapper.toDto(bloc);
    }

    @Override
    public BlocVideoDto getBlocByElement(Long elementId) {
        BlocVideo bloc = blocRepository.findByElementId(elementId)
                .orElseThrow(() -> new RuntimeException("Bloc vidéo non trouvé pour l'élément: " + elementId));
        return blocMapper.toDto(bloc);
    }

    @Override
    public BlocVideoDto createBloc(BlocVideoCreateDto createDto) {
        BlocVideo bloc = new BlocVideo();
        bloc.setUrl(createDto.getUrl());
        bloc.setTitre(createDto.getTitre());
        bloc.setPlateforme(createDto.getPlateforme());
        bloc.setDuree(createDto.getDuree());
        bloc.setLargeur(createDto.getLargeur());
        bloc.setHauteur(createDto.getHauteur());
        bloc.setAutoPlay(createDto.getAutoPlay());
        bloc.setLoop(createDto.getLoop());
        bloc.setControls(createDto.getControls());
        bloc.setMiniature(createDto.getMiniature());
        bloc.setSousTitres(createDto.getSousTitres());
        bloc.setQualite(createDto.getQualite());

        if (createDto.getElementId() != null) {
            ElementCours element = elementRepository.findById(createDto.getElementId())
                    .orElseThrow(() -> new RuntimeException("Élément non trouvé"));
            bloc.setElement(element);
        }

        BlocVideo saved = blocRepository.save(bloc);
        return blocMapper.toDto(saved);
    }

    @Override
    public BlocVideoDto updateBloc(Long id, BlocVideoCreateDto updateDto) {
        BlocVideo bloc = blocRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Bloc vidéo non trouvé avec l'id: " + id));

        bloc.setUrl(updateDto.getUrl());
        bloc.setTitre(updateDto.getTitre());
        bloc.setPlateforme(updateDto.getPlateforme());
        bloc.setDuree(updateDto.getDuree());
        bloc.setLargeur(updateDto.getLargeur());
        bloc.setHauteur(updateDto.getHauteur());
        bloc.setAutoPlay(updateDto.getAutoPlay());
        bloc.setLoop(updateDto.getLoop());
        bloc.setControls(updateDto.getControls());
        bloc.setMiniature(updateDto.getMiniature());
        bloc.setSousTitres(updateDto.getSousTitres());
        bloc.setQualite(updateDto.getQualite());

        BlocVideo updated = blocRepository.save(bloc);
        return blocMapper.toDto(updated);
    }

    @Override
    public void deleteBloc(Long id) {
        blocRepository.deleteById(id);
    }
}
