package com.inatec.courseservice.service;

import com.inatec.courseservice.dto.ElementCoursCreateDto;
import com.inatec.courseservice.dto.ElementCoursDto;

import java.util.List;

public interface ElementCoursService {
    List<ElementCoursDto> getAllElements();
    ElementCoursDto getElementById(Long id);
    List<ElementCoursDto> getElementsByModule(Long moduleId);
    List<ElementCoursDto> getElementsVisibles(Long moduleId);
    ElementCoursDto createElement(ElementCoursCreateDto createDto);
    ElementCoursDto updateElement(Long id, ElementCoursCreateDto updateDto);
    void deleteElement(Long id);
    ElementCoursDto dupliquerElement(Long id);
}
