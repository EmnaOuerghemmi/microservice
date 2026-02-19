package com.inatec.courseservice.entity;

import jakarta.persistence.*;
import lombok.Data;
import java.util.List;

@Entity
@Data
@Table(name = "quiz_evaluations")
public class QuizEvaluation {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @ManyToOne
    @JoinColumn(name = "activite_id")
    private ActivitePedagogique activite;
    
    @Column(nullable = false)
    private String titre;
    
    @Column(length = 2000)
    private String description;
    
    @Column(name = "duree_limite")
    private Integer dureeLimite;
    
    @Column(name = "tentatives_autorisees")
    private Integer tentativesAutorisees;
    
    private String notation;
    
    @Column(columnDefinition = "TEXT")
    private String design;
    
    @Column(columnDefinition = "TEXT")
    private String media;
    
    @Column(name = "note_passage")
    private Float notePassage;
    
    @Column(name = "afficher_correction")
    private Boolean afficherCorrection;
    
    @OneToMany(mappedBy = "quiz", cascade = CascadeType.ALL)
    private List<QuestionQuiz> questions;
    
    public String genererStatistiques() {
        if (questions == null || questions.isEmpty()) return "Aucune question";
        return questions.size() + " question(s) - " + (dureeLimite != null ? dureeLimite + " min" : "Sans limite") + " - " + tentativesAutorisees + " tentative(s)";
    }
}
