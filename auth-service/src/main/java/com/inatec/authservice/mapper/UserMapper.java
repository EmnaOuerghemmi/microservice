package com.inatec.authservice.mapper;

import com.inatec.authservice.entity.User;
import com.inatec.authservice.dto.UserDto;
import org.springframework.stereotype.Component;

@Component
public class UserMapper {
    public UserDto toDto(User user) {
        if (user == null) return null;
        UserDto dto = new UserDto();
        dto.setId(user.getId());
        dto.setFirstName(user.getFirstName());
        dto.setLastName(user.getLastName());
        dto.setEmail(user.getEmail());
        dto.setRole(user.getRole());
        dto.setApproved(user.isApproved());
        dto.setEnabled(user.isEnabled());
        dto.setTelephone(user.getTelephone());
        dto.setSpecialite(user.getSpecialite());
        dto.setStatut(user.getStatut());
        dto.setDateInscription(user.getDateInscription());
        dto.setDisponibilite(user.getDisponibilite());
        return dto;
    }
}
