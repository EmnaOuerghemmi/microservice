package com.inatec.courseservice.service;

import com.inatec.courseservice.dto.OptionQuestionCreateDto;
import com.inatec.courseservice.dto.OptionQuestionDto;
import com.inatec.courseservice.entity.OptionQuestion;
import com.inatec.courseservice.entity.QuestionQuiz;
import com.inatec.courseservice.mapper.OptionQuestionMapper;
import com.inatec.courseservice.repository.OptionQuestionRepository;
import com.inatec.courseservice.repository.QuestionQuizRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class OptionQuestionServiceImpl implements OptionQuestionService {

    private final OptionQuestionRepository optionRepository;
    private final QuestionQuizRepository questionRepository;
    private final OptionQuestionMapper optionMapper;

    public OptionQuestionServiceImpl(OptionQuestionRepository optionRepository,
                                    QuestionQuizRepository questionRepository,
                                    OptionQuestionMapper optionMapper) {
        this.optionRepository = optionRepository;
        this.questionRepository = questionRepository;
        this.optionMapper = optionMapper;
    }

    @Override
    public List<OptionQuestionDto> getAllOptions() {
        return optionRepository.findAll().stream()
                .map(optionMapper::toDto)
                .collect(Collectors.toList());
    }

    @Override
    public OptionQuestionDto getOptionById(Long id) {
        OptionQuestion option = optionRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Option non trouvée avec l'id: " + id));
        return optionMapper.toDto(option);
    }

    @Override
    public List<OptionQuestionDto> getOptionsByQuestion(Long questionId) {
        return optionRepository.findByQuestionIdOrderByOrdreAsc(questionId).stream()
                .map(optionMapper::toDto)
                .collect(Collectors.toList());
    }

    @Override
    public List<OptionQuestionDto> getCorrectOptions(Long questionId) {
        return optionRepository.findByQuestionIdAndCorrecte(questionId, true).stream()
                .map(optionMapper::toDto)
                .collect(Collectors.toList());
    }

    @Override
    public OptionQuestionDto createOption(OptionQuestionCreateDto createDto) {
        OptionQuestion option = new OptionQuestion();
        option.setTexte(createDto.getTexte());
        option.setCorrecte(createDto.getCorrecte());
        option.setFeedback(createDto.getFeedback());
        option.setImage(createDto.getImage());
        option.setOrdre(createDto.getOrdre());

        if (createDto.getQuestionId() != null) {
            QuestionQuiz question = questionRepository.findById(createDto.getQuestionId())
                    .orElseThrow(() -> new RuntimeException("Question non trouvée"));
            option.setQuestion(question);
        }

        OptionQuestion saved = optionRepository.save(option);
        return optionMapper.toDto(saved);
    }

    @Override
    public OptionQuestionDto updateOption(Long id, OptionQuestionCreateDto updateDto) {
        OptionQuestion option = optionRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Option non trouvée avec l'id: " + id));

        option.setTexte(updateDto.getTexte());
        option.setCorrecte(updateDto.getCorrecte());
        option.setFeedback(updateDto.getFeedback());
        option.setImage(updateDto.getImage());
        option.setOrdre(updateDto.getOrdre());

        if (updateDto.getQuestionId() != null) {
            QuestionQuiz question = questionRepository.findById(updateDto.getQuestionId())
                    .orElseThrow(() -> new RuntimeException("Question non trouvée"));
            option.setQuestion(question);
        }

        OptionQuestion updated = optionRepository.save(option);
        return optionMapper.toDto(updated);
    }

    @Override
    public void deleteOption(Long id) {
        optionRepository.deleteById(id);
    }
}
