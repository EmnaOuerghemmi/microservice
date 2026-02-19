package com.inatec.formationservice.dto;
import lombok.Data;
import java.time.LocalDateTime;
@Data
public class SessionFormationCreateDto {
    private LocalDateTime dateDebut;
    private LocalDateTime dateFin;
    private String lieu;
    private Integer nombrePlacesDisponibles;
    private String statut;
    private Long formationId;
    private Long formateurId;
}
