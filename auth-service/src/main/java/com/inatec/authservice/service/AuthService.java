package com.inatec.authservice.service;

import com.inatec.authservice.dto.*;
import com.inatec.authservice.entity.Role;
import com.inatec.authservice.entity.User;
import com.inatec.authservice.repository.UserRepository;
import com.inatec.authservice.security.JwtUtil;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import java.time.LocalDateTime;
import java.util.Random;

@Service
public class AuthService {
    private final AuthenticationManager authenticationManager;
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final EmailService emailService;
    private final JwtUtil jwtUtil;
    private final UserDetailsService userDetailsService;

    public AuthService(AuthenticationManager authenticationManager, UserRepository userRepository,
                       PasswordEncoder passwordEncoder, JwtUtil jwtUtil, UserDetailsService userDetailsService,
                       EmailService emailService) {
        this.authenticationManager = authenticationManager;
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
        this.jwtUtil = jwtUtil;
        this.userDetailsService = userDetailsService;
        this.emailService = emailService;
    }

    public String login(LoginDto loginDto) {
        Authentication authentication = authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(loginDto.getEmail(), loginDto.getPassword()));
        SecurityContextHolder.getContext().setAuthentication(authentication);
        UserDetails userDetails = userDetailsService.loadUserByUsername(loginDto.getEmail());
        return jwtUtil.generateToken(userDetails, loginDto.getEmail());
    }

    public User register(RegisterDto registerDto) {
        if (userRepository.findByEmail(registerDto.getEmail()).isPresent()) {
            throw new RuntimeException("Cet email est déjà utilisé !");
        }
        if (registerDto.getRole() == null) {
            throw new RuntimeException("Le rôle est obligatoire.");
        }
        User user = new User();
        user.setFirstName(registerDto.getFirstName());
        user.setLastName(registerDto.getLastName());
        user.setEmail(registerDto.getEmail());
        user.setPassword(passwordEncoder.encode(registerDto.getPassword()));
        user.setRole(registerDto.getRole());
        user.setTelephone(registerDto.getTelephone());
        user.setSpecialite(registerDto.getSpecialite());
        user.setStatut(registerDto.getStatut());
        user.setDisponibilite(registerDto.getDisponibilite());
        if (registerDto.getRole() == Role.APRENANT) {
            user.setApproved(true);
            user.setEnabled(false);
            String otp = generateOtp();
            user.setOtp(otp);
            user.setOtpGeneratedTime(LocalDateTime.now());
            emailService.sendOtpEmail(registerDto.getEmail(), otp);
        } else {
            user.setApproved(false);
            user.setEnabled(false);
        }
        return userRepository.save(user);
    }

    public void verifyOtp(String email, String otp) {
        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("Utilisateur non trouvé."));
        if (user.isEnabled()) throw new RuntimeException("Le compte est déjà vérifié.");
        if (user.getOtp().equals(otp) && user.getOtpGeneratedTime().plusMinutes(5).isAfter(LocalDateTime.now())) {
            if (user.isApproved()) user.setEnabled(true);
            user.setOtp(null);
            user.setOtpGeneratedTime(null);
            userRepository.save(user);
        } else {
            throw new RuntimeException("Code OTP invalide ou expiré.");
        }
    }

    private String generateOtp() {
        return String.valueOf(100000 + new Random().nextInt(900000));
    }

    public void changePassword(ChangePasswordDto dto) {
        String userEmail = SecurityContextHolder.getContext().getAuthentication().getName();
        User user = userRepository.findByEmail(userEmail)
                .orElseThrow(() -> new RuntimeException("Utilisateur non trouvé."));
        if (!passwordEncoder.matches(dto.getOldPassword(), user.getPassword())) {
            throw new RuntimeException("L'ancien mot de passe est incorrect.");
        }
        user.setPassword(passwordEncoder.encode(dto.getNewPassword()));
        userRepository.save(user);
    }

    public void forgotPassword(String email) {
        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("Aucun compte n'est associé à cet email."));
        String otp = generateOtp();
        user.setOtp(otp);
        user.setOtpGeneratedTime(LocalDateTime.now());
        userRepository.save(user);
        emailService.sendOtpEmail(email, otp);
    }

    public void resetPassword(ResetPasswordDto dto) {
        User user = userRepository.findByEmail(dto.getEmail())
                .orElseThrow(() -> new RuntimeException("Utilisateur non trouvé."));
        if (user.getOtp() != null && user.getOtp().equals(dto.getOtp()) &&
                user.getOtpGeneratedTime().plusMinutes(5).isAfter(LocalDateTime.now())) {
            user.setPassword(passwordEncoder.encode(dto.getNewPassword()));
            user.setOtp(null);
            user.setOtpGeneratedTime(null);
            userRepository.save(user);
        } else {
            throw new RuntimeException("Code OTP invalide ou expiré.");
        }
    }
}
