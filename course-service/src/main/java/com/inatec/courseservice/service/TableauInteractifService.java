package com.inatec.courseservice.service;

import com.inatec.courseservice.dto.TableauInteractifCreateDto;
import com.inatec.courseservice.dto.TableauInteractifDto;

import java.util.List;

public interface TableauInteractifService {
    List<TableauInteractifDto> getAllTableaux();
    TableauInteractifDto getTableauById(Long id);
    List<TableauInteractifDto> getTableauxByCours(Long coursId);
    List<TableauInteractifDto> getTableauxPartages();
    TableauInteractifDto createTableau(TableauInteractifCreateDto createDto);
    TableauInteractifDto updateTableau(Long id, TableauInteractifCreateDto updateDto);
    void deleteTableau(Long id);
}
