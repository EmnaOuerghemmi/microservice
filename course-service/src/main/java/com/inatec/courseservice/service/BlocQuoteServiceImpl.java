package com.inatec.courseservice.service;

import com.inatec.courseservice.dto.BlocQuoteCreateDto;
import com.inatec.courseservice.dto.BlocQuoteDto;
import com.inatec.courseservice.entity.BlocQuote;
import com.inatec.courseservice.entity.ElementCours;
import com.inatec.courseservice.mapper.BlocQuoteMapper;
import com.inatec.courseservice.repository.BlocQuoteRepository;
import com.inatec.courseservice.repository.ElementCoursRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class BlocQuoteServiceImpl implements BlocQuoteService {

    private final BlocQuoteRepository blocRepository;
    private final ElementCoursRepository elementRepository;
    private final BlocQuoteMapper blocMapper;

    public BlocQuoteServiceImpl(BlocQuoteRepository blocRepository,
                               ElementCoursRepository elementRepository,
                               BlocQuoteMapper blocMapper) {
        this.blocRepository = blocRepository;
        this.elementRepository = elementRepository;
        this.blocMapper = blocMapper;
    }

    @Override
    public List<BlocQuoteDto> getAllBlocs() {
        return blocRepository.findAll().stream()
                .map(blocMapper::toDto)
                .collect(Collectors.toList());
    }

    @Override
    public BlocQuoteDto getBlocById(Long id) {
        BlocQuote bloc = blocRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Bloc citation non trouvé avec l'id: " + id));
        return blocMapper.toDto(bloc);
    }

    @Override
    public BlocQuoteDto getBlocByElement(Long elementId) {
        BlocQuote bloc = blocRepository.findByElementId(elementId)
                .orElseThrow(() -> new RuntimeException("Bloc citation non trouvé pour l'élément: " + elementId));
        return blocMapper.toDto(bloc);
    }

    @Override
    public List<BlocQuoteDto> getBlocsByAuteur(String auteur) {
        return blocRepository.findByAuteur(auteur).stream()
                .map(blocMapper::toDto)
                .collect(Collectors.toList());
    }

    @Override
    public BlocQuoteDto createBloc(BlocQuoteCreateDto createDto) {
        BlocQuote bloc = new BlocQuote();
        bloc.setCitation(createDto.getCitation());
        bloc.setAuteur(createDto.getAuteur());
        bloc.setSource(createDto.getSource());
        bloc.setStyle(createDto.getStyle());
        bloc.setCouleur(createDto.getCouleur());
        bloc.setIcone(createDto.getIcone());
        bloc.setAlignement(createDto.getAlignement());
        bloc.setTaille(createDto.getTaille());
        bloc.setItalique(createDto.getItalique());

        if (createDto.getElementId() != null) {
            ElementCours element = elementRepository.findById(createDto.getElementId())
                    .orElseThrow(() -> new RuntimeException("Élément non trouvé"));
            bloc.setElement(element);
        }

        BlocQuote saved = blocRepository.save(bloc);
        return blocMapper.toDto(saved);
    }

    @Override
    public BlocQuoteDto updateBloc(Long id, BlocQuoteCreateDto updateDto) {
        BlocQuote bloc = blocRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Bloc citation non trouvé avec l'id: " + id));

        bloc.setCitation(updateDto.getCitation());
        bloc.setAuteur(updateDto.getAuteur());
        bloc.setSource(updateDto.getSource());
        bloc.setStyle(updateDto.getStyle());
        bloc.setCouleur(updateDto.getCouleur());
        bloc.setIcone(updateDto.getIcone());
        bloc.setAlignement(updateDto.getAlignement());
        bloc.setTaille(updateDto.getTaille());
        bloc.setItalique(updateDto.getItalique());

        BlocQuote updated = blocRepository.save(bloc);
        return blocMapper.toDto(updated);
    }

    @Override
    public void deleteBloc(Long id) {
        blocRepository.deleteById(id);
    }
}
