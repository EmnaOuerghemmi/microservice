package com.inatec.authservice.service;

import com.inatec.authservice.dto.CompetenceCreateDto;
import com.inatec.authservice.dto.CompetenceDto;
import com.inatec.authservice.entity.Competence;
import com.inatec.authservice.mapper.CompetenceMapper;
import com.inatec.authservice.repository.CompetenceRepository;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class CompetenceServiceImpl implements CompetenceService {
    private final CompetenceRepository repository;
    private final CompetenceMapper mapper;

    public CompetenceServiceImpl(CompetenceRepository repository, CompetenceMapper mapper) {
        this.repository = repository;
        this.mapper = mapper;
    }

    @Override
    public List<CompetenceDto> getAll() {
        return repository.findAll().stream().map(mapper::toDto).collect(Collectors.toList());
    }

    @Override
    public CompetenceDto getById(Long id) {
        return mapper.toDto(repository.findById(id).orElseThrow(() -> new RuntimeException("Competence not found")));
    }

    @Override
    public CompetenceDto create(CompetenceCreateDto dto) {
        Competence c = new Competence();
        c.setNom(dto.getNom());
        c.setDescription(dto.getDescription());
        c.setNiveau(dto.getNiveau());
        c.setDomaine(dto.getDomaine());
        return mapper.toDto(repository.save(c));
    }

    @Override
    public CompetenceDto update(Long id, CompetenceCreateDto dto) {
        Competence c = repository.findById(id).orElseThrow(() -> new RuntimeException("Competence not found"));
        c.setNom(dto.getNom());
        c.setDescription(dto.getDescription());
        c.setNiveau(dto.getNiveau());
        c.setDomaine(dto.getDomaine());
        return mapper.toDto(repository.save(c));
    }

    @Override
    public void delete(Long id) {
        repository.deleteById(id);
    }
}
