package com.inatec.courseservice.service;

import com.inatec.courseservice.dto.CoursFormateurCreateDto;
import com.inatec.courseservice.dto.CoursFormateurDto;

import java.util.List;

public interface CoursFormateurService {
    List<CoursFormateurDto> getAllCours();
    CoursFormateurDto getCoursById(Long id);
    List<CoursFormateurDto> getCoursByFormateur(Long formateurId);
    List<CoursFormateurDto> getCoursByNiveau(String niveau);
    List<CoursFormateurDto> getCoursByStatut(String statut);
    CoursFormateurDto createCours(CoursFormateurCreateDto createDto);
    CoursFormateurDto updateCours(Long id, CoursFormateurCreateDto updateDto);
    void deleteCours(Long id);
    CoursFormateurDto publierCours(Long id);
    CoursFormateurDto archiverCours(Long id);
    CoursFormateurDto dupliquerCours(Long id);
}
