package com.inatec.courseservice.service;

import com.inatec.courseservice.dto.BlocListeCreateDto;
import com.inatec.courseservice.dto.BlocListeDto;
import com.inatec.courseservice.entity.BlocListe;
import com.inatec.courseservice.entity.ElementCours;
import com.inatec.courseservice.mapper.BlocListeMapper;
import com.inatec.courseservice.repository.BlocListeRepository;
import com.inatec.courseservice.repository.ElementCoursRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class BlocListeServiceImpl implements BlocListeService {

    private final BlocListeRepository blocRepository;
    private final ElementCoursRepository elementRepository;
    private final BlocListeMapper blocMapper;

    public BlocListeServiceImpl(BlocListeRepository blocRepository,
                               ElementCoursRepository elementRepository,
                               BlocListeMapper blocMapper) {
        this.blocRepository = blocRepository;
        this.elementRepository = elementRepository;
        this.blocMapper = blocMapper;
    }

    @Override
    public List<BlocListeDto> getAllBlocs() {
        return blocRepository.findAll().stream()
                .map(blocMapper::toDto)
                .collect(Collectors.toList());
    }

    @Override
    public BlocListeDto getBlocById(Long id) {
        BlocListe bloc = blocRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Bloc liste non trouvé avec l'id: " + id));
        return blocMapper.toDto(bloc);
    }

    @Override
    public BlocListeDto getBlocByElement(Long elementId) {
        BlocListe bloc = blocRepository.findByElementId(elementId)
                .orElseThrow(() -> new RuntimeException("Bloc liste non trouvé pour l'élément: " + elementId));
        return blocMapper.toDto(bloc);
    }

    @Override
    public List<BlocListeDto> getBlocsByType(String type) {
        return blocRepository.findByType(type).stream()
                .map(blocMapper::toDto)
                .collect(Collectors.toList());
    }

    @Override
    public BlocListeDto createBloc(BlocListeCreateDto createDto) {
        BlocListe bloc = new BlocListe();
        bloc.setElements(createDto.getElements());
        bloc.setType(createDto.getType());
        bloc.setStylePuces(createDto.getStylePuces());
        bloc.setCouleur(createDto.getCouleur());
        bloc.setImbriquee(createDto.getImbriquee());
        bloc.setIcones(createDto.getIcones());
        bloc.setEspacement(createDto.getEspacement());
        bloc.setIndentation(createDto.getIndentation());

        if (createDto.getElementId() != null) {
            ElementCours element = elementRepository.findById(createDto.getElementId())
                    .orElseThrow(() -> new RuntimeException("Élément non trouvé"));
            bloc.setElement(element);
        }

        BlocListe saved = blocRepository.save(bloc);
        return blocMapper.toDto(saved);
    }

    @Override
    public BlocListeDto updateBloc(Long id, BlocListeCreateDto updateDto) {
        BlocListe bloc = blocRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Bloc liste non trouvé avec l'id: " + id));

        bloc.setElements(updateDto.getElements());
        bloc.setType(updateDto.getType());
        bloc.setStylePuces(updateDto.getStylePuces());
        bloc.setCouleur(updateDto.getCouleur());
        bloc.setImbriquee(updateDto.getImbriquee());
        bloc.setIcones(updateDto.getIcones());
        bloc.setEspacement(updateDto.getEspacement());
        bloc.setIndentation(updateDto.getIndentation());

        BlocListe updated = blocRepository.save(bloc);
        return blocMapper.toDto(updated);
    }

    @Override
    public void deleteBloc(Long id) {
        blocRepository.deleteById(id);
    }
}
