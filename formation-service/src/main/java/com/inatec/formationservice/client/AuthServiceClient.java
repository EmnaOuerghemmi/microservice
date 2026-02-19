package com.inatec.formationservice.client;

import com.inatec.formationservice.dto.UserDto;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient(name = "auth-service")
public interface AuthServiceClient {
    @GetMapping("/api/admin/users/{id}")
    UserDto getUserById(@PathVariable("id") Long id);
}
