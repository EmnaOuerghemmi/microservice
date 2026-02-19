package com.inatec.courseservice.service;

import com.inatec.courseservice.dto.OptionQuestionCreateDto;
import com.inatec.courseservice.dto.OptionQuestionDto;

import java.util.List;

public interface OptionQuestionService {
    List<OptionQuestionDto> getAllOptions();
    OptionQuestionDto getOptionById(Long id);
    List<OptionQuestionDto> getOptionsByQuestion(Long questionId);
    List<OptionQuestionDto> getCorrectOptions(Long questionId);
    OptionQuestionDto createOption(OptionQuestionCreateDto createDto);
    OptionQuestionDto updateOption(Long id, OptionQuestionCreateDto updateDto);
    void deleteOption(Long id);
}
