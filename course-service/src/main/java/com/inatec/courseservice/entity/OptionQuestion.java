package com.inatec.courseservice.entity;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Data
@Table(name = "options_question")
public class OptionQuestion {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @ManyToOne
    @JoinColumn(name = "question_id")
    private QuestionQuiz question;
    
    @Column(nullable = false, length = 1000)
    private String texte;
    
    @Column(nullable = false)
    private Boolean correcte = false;
    
    @Column(length = 500)
    private String feedback;
    
    private String image;
    private Integer ordre;
}
