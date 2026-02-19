package com.inatec.authservice.dto;
import com.inatec.authservice.entity.Role;
import lombok.Data;
@Data
public class UserUpdateDto {
    private String firstName;
    private String lastName;
    private String email;
    private Role role;
    private boolean enabled;
    private boolean approved;
    private String telephone;
    private String specialite;
    private String statut;
    private Boolean disponibilite;
}
