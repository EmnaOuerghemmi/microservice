package com.inatec.formateurservice.dto;

import lombok.Data;
import java.time.LocalDateTime;

@Data
public class MessagerieFormateurDto {
    private Long id;
    private Long formateurId;
    private String formateurNom;
    private Long destinataireId;
    private String destinataireNom;
    private String sujet;
    private String message;
    private LocalDateTime dateEnvoi;
    private LocalDateTime dateLecture;
    private Boolean lu;
    private String priorite;
    private String type;
    private Long messageParentId;
    private String pieceJointe;
    private Boolean archive;
}
