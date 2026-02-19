package com.inatec.courseservice.service;

import com.inatec.courseservice.dto.BlocImageCreateDto;
import com.inatec.courseservice.dto.BlocImageDto;
import com.inatec.courseservice.entity.BlocImage;
import com.inatec.courseservice.entity.ElementCours;
import com.inatec.courseservice.mapper.BlocImageMapper;
import com.inatec.courseservice.repository.BlocImageRepository;
import com.inatec.courseservice.repository.ElementCoursRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class BlocImageServiceImpl implements BlocImageService {

    private final BlocImageRepository blocRepository;
    private final ElementCoursRepository elementRepository;
    private final BlocImageMapper blocMapper;

    public BlocImageServiceImpl(BlocImageRepository blocRepository,
                               ElementCoursRepository elementRepository,
                               BlocImageMapper blocMapper) {
        this.blocRepository = blocRepository;
        this.elementRepository = elementRepository;
        this.blocMapper = blocMapper;
    }

    @Override
    public List<BlocImageDto> getAllBlocs() {
        return blocRepository.findAll().stream()
                .map(blocMapper::toDto)
                .collect(Collectors.toList());
    }

    @Override
    public BlocImageDto getBlocById(Long id) {
        BlocImage bloc = blocRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Bloc image non trouvé avec l'id: " + id));
        return blocMapper.toDto(bloc);
    }

    @Override
    public BlocImageDto getBlocByElement(Long elementId) {
        BlocImage bloc = blocRepository.findByElementId(elementId)
                .orElseThrow(() -> new RuntimeException("Bloc image non trouvé pour l'élément: " + elementId));
        return blocMapper.toDto(bloc);
    }

    @Override
    public BlocImageDto createBloc(BlocImageCreateDto createDto) {
        BlocImage bloc = new BlocImage();
        bloc.setUrl(createDto.getUrl());
        bloc.setTitre(createDto.getTitre());
        bloc.setLegende(createDto.getLegende());
        bloc.setTexteAlternatif(createDto.getTexteAlternatif());
        bloc.setLargeur(createDto.getLargeur());
        bloc.setHauteur(createDto.getHauteur());
        bloc.setAlignement(createDto.getAlignement());
        bloc.setResponsive(createDto.getResponsive());
        bloc.setEffet(createDto.getEffet());
        bloc.setFiltres(createDto.getFiltres());
        bloc.setLien(createDto.getLien());
        bloc.setZoomActive(createDto.getZoomActive());

        if (createDto.getElementId() != null) {
            ElementCours element = elementRepository.findById(createDto.getElementId())
                    .orElseThrow(() -> new RuntimeException("Élément non trouvé"));
            bloc.setElement(element);
        }

        BlocImage saved = blocRepository.save(bloc);
        return blocMapper.toDto(saved);
    }

    @Override
    public BlocImageDto updateBloc(Long id, BlocImageCreateDto updateDto) {
        BlocImage bloc = blocRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Bloc image non trouvé avec l'id: " + id));

        bloc.setUrl(updateDto.getUrl());
        bloc.setTitre(updateDto.getTitre());
        bloc.setLegende(updateDto.getLegende());
        bloc.setTexteAlternatif(updateDto.getTexteAlternatif());
        bloc.setLargeur(updateDto.getLargeur());
        bloc.setHauteur(updateDto.getHauteur());
        bloc.setAlignement(updateDto.getAlignement());
        bloc.setResponsive(updateDto.getResponsive());
        bloc.setEffet(updateDto.getEffet());
        bloc.setFiltres(updateDto.getFiltres());
        bloc.setLien(updateDto.getLien());
        bloc.setZoomActive(updateDto.getZoomActive());

        BlocImage updated = blocRepository.save(bloc);
        return blocMapper.toDto(updated);
    }

    @Override
    public void deleteBloc(Long id) {
        blocRepository.deleteById(id);
    }
}
