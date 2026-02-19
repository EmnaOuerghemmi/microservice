package com.inatec.authservice.dto;
import lombok.Data;
import java.time.LocalDateTime;
@Data
public class CompetenceDto {
    private Long id;
    private String nom;
    private String description;
    private String niveau;
    private String domaine;
    private LocalDateTime dateCreation;
}
