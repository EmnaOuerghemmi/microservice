package com.inatec.authservice.service;
import com.inatec.authservice.dto.CompetenceCreateDto;
import com.inatec.authservice.dto.CompetenceDto;
import java.util.List;

public interface CompetenceService {
    List<CompetenceDto> getAll();
    CompetenceDto getById(Long id);
    CompetenceDto create(CompetenceCreateDto dto);
    CompetenceDto update(Long id, CompetenceCreateDto dto);
    void delete(Long id);
}
