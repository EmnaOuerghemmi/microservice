package com.inatec.authservice.entity;

import jakarta.persistence.*;
import lombok.Data;
import java.time.LocalDateTime;
import java.util.List;

@Entity
@Data
@Table(name = "competences")
public class Competence {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(nullable = false)
    private String nom;
    @Column(length = 2000)
    private String description;
    private String niveau;
    private String domaine;
    @Column(name = "date_creation")
    private LocalDateTime dateCreation;
    @ManyToMany
    @JoinTable(name = "user_competences",
        joinColumns = @JoinColumn(name = "competence_id"),
        inverseJoinColumns = @JoinColumn(name = "user_id"))
    private List<User> users;

    @PrePersist
    protected void onCreate() {
        if (dateCreation == null) dateCreation = LocalDateTime.now();
    }
}
