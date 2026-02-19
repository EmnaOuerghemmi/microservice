package com.inatec.authservice.dto;
import com.inatec.authservice.entity.Role;
import lombok.Data;
@Data
public class RegisterDto {
    private String firstName;
    private String lastName;
    private String email;
    private String password;
    private Role role;
    private String telephone;
    private String specialite;
    private String statut;
    private Boolean disponibilite;
}
