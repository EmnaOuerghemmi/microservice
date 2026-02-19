package com.inatec.authservice.dto;
import lombok.Data;
@Data
public class CompetenceCreateDto {
    private String nom;
    private String description;
    private String niveau;
    private String domaine;
}
