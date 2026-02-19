package com.inatec.courseservice.entity;

import jakarta.persistence.*;
import lombok.Data;
import java.time.LocalDateTime;

@Entity
@Data
@Table(name = "blocs_code")
public class BlocCode {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @ManyToOne
    @JoinColumn(name = "element_id")
    private ElementCours element;
    
    @Column(columnDefinition = "TEXT", nullable = false)
    private String code;
    
    @Column(nullable = false)
    private String langage;
    
    private String titre;
    private String theme;
    private Boolean numerotationLignes = true;
    private Boolean coloration = true;
    private Boolean copiable = true;
    private Boolean executable = false;
    
    @Column(columnDefinition = "TEXT")
    private String lignesSurlignees;
    
    @Column(columnDefinition = "TEXT")
    private String commentaires;
    
    private LocalDateTime dateCreation;
    private LocalDateTime dateModification;
    
    @PrePersist
    public void prePersist() {
        if (this.dateCreation == null) this.dateCreation = LocalDateTime.now();
        if (this.theme == null) this.theme = "Dark";
    }
    
    @PreUpdate
    public void preUpdate() { this.dateModification = LocalDateTime.now(); }
    
    public int compterLignes() {
        if (code == null || code.isEmpty()) return 0;
        return code.split("\n").length;
    }
    
    public String obtenirApercu(int nbLignes) {
        if (code == null || code.isEmpty()) return "";
        String[] lignes = code.split("\n");
        if (lignes.length <= nbLignes) return code;
        StringBuilder apercu = new StringBuilder();
        for (int i = 0; i < nbLignes; i++) apercu.append(lignes[i]).append("\n");
        apercu.append("...");
        return apercu.toString();
    }
}
