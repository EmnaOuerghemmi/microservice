package com.inatec.courseservice.service;

import com.inatec.courseservice.dto.BlocCodeCreateDto;
import com.inatec.courseservice.dto.BlocCodeDto;
import com.inatec.courseservice.entity.BlocCode;
import com.inatec.courseservice.entity.ElementCours;
import com.inatec.courseservice.mapper.BlocCodeMapper;
import com.inatec.courseservice.repository.BlocCodeRepository;
import com.inatec.courseservice.repository.ElementCoursRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class BlocCodeServiceImpl implements BlocCodeService {

    private final BlocCodeRepository blocRepository;
    private final ElementCoursRepository elementRepository;
    private final BlocCodeMapper blocMapper;

    public BlocCodeServiceImpl(BlocCodeRepository blocRepository,
                              ElementCoursRepository elementRepository,
                              BlocCodeMapper blocMapper) {
        this.blocRepository = blocRepository;
        this.elementRepository = elementRepository;
        this.blocMapper = blocMapper;
    }

    @Override
    public List<BlocCodeDto> getAllBlocs() {
        return blocRepository.findAll().stream()
                .map(blocMapper::toDto)
                .collect(Collectors.toList());
    }

    @Override
    public BlocCodeDto getBlocById(Long id) {
        BlocCode bloc = blocRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Bloc code non trouvé avec l'id: " + id));
        return blocMapper.toDto(bloc);
    }

    @Override
    public BlocCodeDto getBlocByElement(Long elementId) {
        BlocCode bloc = blocRepository.findByElementId(elementId)
                .orElseThrow(() -> new RuntimeException("Bloc code non trouvé pour l'élément: " + elementId));
        return blocMapper.toDto(bloc);
    }

    @Override
    public List<BlocCodeDto> getBlocsByLangage(String langage) {
        return blocRepository.findByLangage(langage).stream()
                .map(blocMapper::toDto)
                .collect(Collectors.toList());
    }

    @Override
    public BlocCodeDto createBloc(BlocCodeCreateDto createDto) {
        BlocCode bloc = new BlocCode();
        bloc.setCode(createDto.getCode());
        bloc.setLangage(createDto.getLangage());
        bloc.setTitre(createDto.getTitre());
        bloc.setTheme(createDto.getTheme());
        bloc.setNumerotationLignes(createDto.getNumerotationLignes());
        bloc.setColoration(createDto.getColoration());
        bloc.setCopiable(createDto.getCopiable());
        bloc.setExecutable(createDto.getExecutable());
        bloc.setLignesSurlignees(createDto.getLignesSurlignees());
        bloc.setCommentaires(createDto.getCommentaires());

        if (createDto.getElementId() != null) {
            ElementCours element = elementRepository.findById(createDto.getElementId())
                    .orElseThrow(() -> new RuntimeException("Élément non trouvé"));
            bloc.setElement(element);
        }

        BlocCode saved = blocRepository.save(bloc);
        return blocMapper.toDto(saved);
    }

    @Override
    public BlocCodeDto updateBloc(Long id, BlocCodeCreateDto updateDto) {
        BlocCode bloc = blocRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Bloc code non trouvé avec l'id: " + id));

        bloc.setCode(updateDto.getCode());
        bloc.setLangage(updateDto.getLangage());
        bloc.setTitre(updateDto.getTitre());
        bloc.setTheme(updateDto.getTheme());
        bloc.setNumerotationLignes(updateDto.getNumerotationLignes());
        bloc.setColoration(updateDto.getColoration());
        bloc.setCopiable(updateDto.getCopiable());
        bloc.setExecutable(updateDto.getExecutable());
        bloc.setLignesSurlignees(updateDto.getLignesSurlignees());
        bloc.setCommentaires(updateDto.getCommentaires());

        BlocCode updated = blocRepository.save(bloc);
        return blocMapper.toDto(updated);
    }

    @Override
    public void deleteBloc(Long id) {
        blocRepository.deleteById(id);
    }
}
