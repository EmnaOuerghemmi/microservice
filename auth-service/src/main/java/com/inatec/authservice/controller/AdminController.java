package com.inatec.authservice.controller;

import com.inatec.authservice.dto.UserDto;
import com.inatec.authservice.dto.UserUpdateDto;
import com.inatec.authservice.entity.User;
import com.inatec.authservice.repository.UserRepository;
import com.inatec.authservice.service.AdminService;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/admin/users")
@PreAuthorize("hasRole('ADMIN')")
public class AdminController {
    private final AdminService adminService;
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    public AdminController(AdminService adminService, UserRepository userRepository, PasswordEncoder passwordEncoder) {
        this.adminService = adminService;
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @GetMapping("/pending-approvals")
    public List<User> getPendingApprovals() {
        return userRepository.findByApproved(false);
    }

    @PostMapping("/approve/{userId}")
    public ResponseEntity<String> approveUser(@PathVariable Long userId) {
        User user = userRepository.findById(userId).orElseThrow(() -> new RuntimeException("Utilisateur non trouvé."));
        user.setApproved(true);
        userRepository.save(user);
        return ResponseEntity.ok("Utilisateur " + userId + " approuvé.");
    }

    @GetMapping
    public List<UserDto> getAllUsers() {
        return adminService.getAllUsers();
    }

    @GetMapping("/{id}")
    public ResponseEntity<UserDto> getUserById(@PathVariable Long id) {
        User user = userRepository.findById(id).orElseThrow(() -> new RuntimeException("Utilisateur non trouvé"));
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
        return ResponseEntity.ok(dto);
    }

    @PostMapping
    public ResponseEntity<User> createUser(@RequestBody UserUpdateDto dto) {
        if (userRepository.findByEmail(dto.getEmail()).isPresent()) {
            throw new RuntimeException("Cet email est déjà utilisé !");
        }
        User user = new User();
        user.setFirstName(dto.getFirstName());
        user.setLastName(dto.getLastName());
        user.setEmail(dto.getEmail());
        user.setRole(dto.getRole());
        user.setEnabled(dto.isEnabled());
        user.setApproved(dto.isApproved());
        user.setTelephone(dto.getTelephone());
        user.setSpecialite(dto.getSpecialite());
        user.setStatut(dto.getStatut());
        user.setDisponibilite(dto.getDisponibilite());
        user.setPassword(passwordEncoder.encode("Password123!"));
        return ResponseEntity.ok(userRepository.save(user));
    }

    @PutMapping("/{id}")
    public ResponseEntity<User> updateUser(@PathVariable Long id, @RequestBody UserUpdateDto dto) {
        User user = userRepository.findById(id).orElseThrow(() -> new RuntimeException("Utilisateur non trouvé"));
        user.setFirstName(dto.getFirstName());
        user.setLastName(dto.getLastName());
        user.setEmail(dto.getEmail());
        user.setRole(dto.getRole());
        user.setEnabled(dto.isEnabled());
        user.setApproved(dto.isApproved());
        user.setTelephone(dto.getTelephone());
        user.setSpecialite(dto.getSpecialite());
        user.setStatut(dto.getStatut());
        user.setDisponibilite(dto.getDisponibilite());
        return ResponseEntity.ok(userRepository.save(user));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteUser(@PathVariable Long id) {
        userRepository.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}
