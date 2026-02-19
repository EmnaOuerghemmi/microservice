package com.inatec.courseservice.entity;

import jakarta.persistence.*;
import lombok.Data;
import java.util.List;

@Entity
@Data
@Table(name = "modules_cours")
public class ModuleCours {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @ManyToOne
    @JoinColumn(name = "cours_id")
    private CoursFormateur cours;
    
    @Column(nullable = false)
    private String titre;
    
    @Column(length = 2000)
    private String description;
    
    private Integer ordre;
    
    @Column(name = "duree_estimee")
    private Integer dureeEstimee;
    
    private String couleur;
    private String icone;
    
    @OneToMany(mappedBy = "module", cascade = CascadeType.ALL)
    private List<ActivitePedagogique> activites;
    
    public String estimerCharge() {
        if (dureeEstimee == null) return "Non estimé";
        if (dureeEstimee < 30) return "Courte (< 30 min)";
        if (dureeEstimee < 60) return "Moyenne (30-60 min)";
        if (dureeEstimee < 120) return "Longue (1-2h)";
        return "Très longue (> 2h)";
    }
}
