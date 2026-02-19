package com.inatec.courseservice.service;

import com.inatec.courseservice.dto.BlocFichierCreateDto;
import com.inatec.courseservice.dto.BlocFichierDto;
import com.inatec.courseservice.entity.BlocFichier;
import com.inatec.courseservice.entity.ElementCours;
import com.inatec.courseservice.mapper.BlocFichierMapper;
import com.inatec.courseservice.repository.BlocFichierRepository;
import com.inatec.courseservice.repository.ElementCoursRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class BlocFichierServiceImpl implements BlocFichierService {

    private final BlocFichierRepository blocRepository;
    private final ElementCoursRepository elementRepository;
    private final BlocFichierMapper blocMapper;

    public BlocFichierServiceImpl(BlocFichierRepository blocRepository,
                                 ElementCoursRepository elementRepository,
                                 BlocFichierMapper blocMapper) {
        this.blocRepository = blocRepository;
        this.elementRepository = elementRepository;
        this.blocMapper = blocMapper;
    }

    @Override
    public List<BlocFichierDto> getAllBlocs() {
        return blocRepository.findAll().stream()
                .map(blocMapper::toDto)
                .collect(Collectors.toList());
    }

    @Override
    public BlocFichierDto getBlocById(Long id) {
        BlocFichier bloc = blocRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Bloc fichier non trouvé avec l'id: " + id));
        return blocMapper.toDto(bloc);
    }

    @Override
    public BlocFichierDto getBlocByElement(Long elementId) {
        BlocFichier bloc = blocRepository.findByElementId(elementId)
                .orElseThrow(() -> new RuntimeException("Bloc fichier non trouvé pour l'élément: " + elementId));
        return blocMapper.toDto(bloc);
    }

    @Override
    public BlocFichierDto createBloc(BlocFichierCreateDto createDto) {
        BlocFichier bloc = new BlocFichier();
        bloc.setUrl(createDto.getUrl());
        bloc.setNom(createDto.getNom());
        bloc.setType(createDto.getType());
        bloc.setTaille(createDto.getTaille());
        bloc.setDescription(createDto.getDescription());
        bloc.setIcone(createDto.getIcone());
        bloc.setTelechargeable(createDto.getTelechargeable());
        bloc.setPrevisualisation(createDto.getPrevisualisation());

        if (createDto.getElementId() != null) {
            ElementCours element = elementRepository.findById(createDto.getElementId())
                    .orElseThrow(() -> new RuntimeException("Élément non trouvé"));
            bloc.setElement(element);
        }

        BlocFichier saved = blocRepository.save(bloc);
        return blocMapper.toDto(saved);
    }

    @Override
    public BlocFichierDto updateBloc(Long id, BlocFichierCreateDto updateDto) {
        BlocFichier bloc = blocRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Bloc fichier non trouvé avec l'id: " + id));

        bloc.setUrl(updateDto.getUrl());
        bloc.setNom(updateDto.getNom());
        bloc.setType(updateDto.getType());
        bloc.setTaille(updateDto.getTaille());
        bloc.setDescription(updateDto.getDescription());
        bloc.setIcone(updateDto.getIcone());
        bloc.setTelechargeable(updateDto.getTelechargeable());
        bloc.setPrevisualisation(updateDto.getPrevisualisation());

        BlocFichier updated = blocRepository.save(bloc);
        return blocMapper.toDto(updated);
    }

    @Override
    public void deleteBloc(Long id) {
        blocRepository.deleteById(id);
    }

    @Override
    public BlocFichierDto incrementerTelechargement(Long id) {
        BlocFichier bloc = blocRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Bloc fichier non trouvé avec l'id: " + id));
        bloc.incrementerTelechargements();
        BlocFichier updated = blocRepository.save(bloc);
        return blocMapper.toDto(updated);
    }
}
