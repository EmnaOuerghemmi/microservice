package com.inatec.courseservice.entity;

import jakarta.persistence.*;
import lombok.Data;
import java.util.List;

@Entity
@Data
@Table(name = "questions_quiz")
public class QuestionQuiz {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @ManyToOne
    @JoinColumn(name = "quiz_id")
    private QuizEvaluation quiz;
    
    @Column(nullable = false, length = 2000)
    private String enonce;
    
    @Column(nullable = false)
    private String type;
    
    private Float points;
    private String media;
    private String difficulte;
    private Integer ordre;
    
    @Column(length = 1000)
    private String explication;
    
    @OneToMany(mappedBy = "question", cascade = CascadeType.ALL)
    private List<OptionQuestion> options;
    
    public boolean validerReponse(Long optionId) {
        if (options == null || optionId == null) return false;
        return options.stream().anyMatch(o -> o.getId().equals(optionId) && o.getCorrecte());
    }
}
