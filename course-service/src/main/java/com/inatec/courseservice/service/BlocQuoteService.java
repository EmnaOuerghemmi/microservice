package com.inatec.courseservice.service;

import com.inatec.courseservice.dto.BlocQuoteCreateDto;
import com.inatec.courseservice.dto.BlocQuoteDto;

import java.util.List;

public interface BlocQuoteService {
    List<BlocQuoteDto> getAllBlocs();
    BlocQuoteDto getBlocById(Long id);
    BlocQuoteDto getBlocByElement(Long elementId);
    List<BlocQuoteDto> getBlocsByAuteur(String auteur);
    BlocQuoteDto createBloc(BlocQuoteCreateDto createDto);
    BlocQuoteDto updateBloc(Long id, BlocQuoteCreateDto updateDto);
    void deleteBloc(Long id);
}
