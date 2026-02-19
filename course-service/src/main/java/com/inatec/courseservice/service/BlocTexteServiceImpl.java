package com.inatec.courseservice.service;

import com.inatec.courseservice.dto.BlocTexteCreateDto;
import com.inatec.courseservice.dto.BlocTexteDto;
import com.inatec.courseservice.entity.BlocTexte;
import com.inatec.courseservice.entity.ElementCours;
import com.inatec.courseservice.mapper.BlocTexteMapper;
import com.inatec.courseservice.repository.BlocTexteRepository;
import com.inatec.courseservice.repository.ElementCoursRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class BlocTexteServiceImpl implements BlocTexteService {

    private final BlocTexteRepository blocRepository;
    private final ElementCoursRepository elementRepository;
    private final BlocTexteMapper blocMapper;

    public BlocTexteServiceImpl(BlocTexteRepository blocRepository,
                               ElementCoursRepository elementRepository,
                               BlocTexteMapper blocMapper) {
        this.blocRepository = blocRepository;
        this.elementRepository = elementRepository;
        this.blocMapper = blocMapper;
    }

    @Override
    public List<BlocTexteDto> getAllBlocs() {
        return blocRepository.findAll().stream()
                .map(blocMapper::toDto)
                .collect(Collectors.toList());
    }

    @Override
    public BlocTexteDto getBlocById(Long id) {
        BlocTexte bloc = blocRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Bloc texte non trouvé avec l'id: " + id));
        return blocMapper.toDto(bloc);
    }

    @Override
    public BlocTexteDto getBlocByElement(Long elementId) {
        BlocTexte bloc = blocRepository.findByElementId(elementId)
                .orElseThrow(() -> new RuntimeException("Bloc texte non trouvé pour l'élément: " + elementId));
        return blocMapper.toDto(bloc);
    }

    @Override
    public BlocTexteDto createBloc(BlocTexteCreateDto createDto) {
        BlocTexte bloc = new BlocTexte();
        bloc.setContenu(createDto.getContenu());
        bloc.setPolice(createDto.getPolice());
        bloc.setTaille(createDto.getTaille());
        bloc.setCouleur(createDto.getCouleur());
        bloc.setCouleurFond(createDto.getCouleurFond());
        bloc.setGras(createDto.getGras());
        bloc.setItalique(createDto.getItalique());
        bloc.setSouligne(createDto.getSouligne());
        bloc.setAlignement(createDto.getAlignement());
        bloc.setInterLigne(createDto.getInterLigne());
        bloc.setFormatage(createDto.getFormatage());

        if (createDto.getElementId() != null) {
            ElementCours element = elementRepository.findById(createDto.getElementId())
                    .orElseThrow(() -> new RuntimeException("Élément non trouvé"));
            bloc.setElement(element);
        }

        BlocTexte saved = blocRepository.save(bloc);
        return blocMapper.toDto(saved);
    }

    @Override
    public BlocTexteDto updateBloc(Long id, BlocTexteCreateDto updateDto) {
        BlocTexte bloc = blocRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Bloc texte non trouvé avec l'id: " + id));

        bloc.setContenu(updateDto.getContenu());
        bloc.setPolice(updateDto.getPolice());
        bloc.setTaille(updateDto.getTaille());
        bloc.setCouleur(updateDto.getCouleur());
        bloc.setCouleurFond(updateDto.getCouleurFond());
        bloc.setGras(updateDto.getGras());
        bloc.setItalique(updateDto.getItalique());
        bloc.setSouligne(updateDto.getSouligne());
        bloc.setAlignement(updateDto.getAlignement());
        bloc.setInterLigne(updateDto.getInterLigne());
        bloc.setFormatage(updateDto.getFormatage());

        BlocTexte updated = blocRepository.save(bloc);
        return blocMapper.toDto(updated);
    }

    @Override
    public void deleteBloc(Long id) {
        blocRepository.deleteById(id);
    }
}
