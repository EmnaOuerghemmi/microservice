package com.inatec.authservice.config;

import com.inatec.authservice.entity.Role;
import com.inatec.authservice.entity.User;
import com.inatec.authservice.repository.UserRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.password.PasswordEncoder;
import java.time.LocalDateTime;

@Configuration
public class DataInitializer {
    @Bean
    CommandLineRunner initDatabase(UserRepository userRepository, PasswordEncoder passwordEncoder) {
        return args -> {
            if (userRepository.findByEmail("emna.ouerghemmi@esprit.tn").isEmpty()) {
                User admin = new User();
                admin.setFirstName("Admin");
                admin.setLastName("INATEC");
                admin.setEmail("emna.ouerghemmi@esprit.tn");
                admin.setPassword(passwordEncoder.encode("Admin123?"));
                admin.setRole(Role.ADMIN);
                admin.setEnabled(true);
                admin.setApproved(true);
                admin.setDateInscription(LocalDateTime.now());
                userRepository.save(admin);
                System.out.println("Admin user created: emna.ouerghemmi@esprit.tn");
            }
        };
    }
}
