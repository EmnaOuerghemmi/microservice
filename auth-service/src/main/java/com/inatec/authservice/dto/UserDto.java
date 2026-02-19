package com.inatec.authservice.dto;
import com.inatec.authservice.entity.Role;
import lombok.Data;
import java.time.LocalDateTime;
@Data
public class UserDto {
    private Long id;
    private String firstName;
    private String lastName;
    private String email;
    private Role role;
    private boolean approved;
    private boolean enabled;
    private String telephone;
    private String specialite;
    private String statut;
    private LocalDateTime dateInscription;
    private Boolean disponibilite;
}
