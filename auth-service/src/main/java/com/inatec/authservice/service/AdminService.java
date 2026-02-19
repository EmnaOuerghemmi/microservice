package com.inatec.authservice.service;
import com.inatec.authservice.dto.UserDto;
import java.util.List;

public interface AdminService {
    List<UserDto> getAllUsers();
}
