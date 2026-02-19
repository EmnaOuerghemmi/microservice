package com.inatec.authservice.repository;

import com.inatec.authservice.entity.Otp;
import com.inatec.authservice.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.Optional;

@Repository
public interface OtpRepository extends JpaRepository<Otp, Integer> {
    Optional<Otp> findByCodeAndUser(String code, User user);
    Optional<Otp> findByUser(User user);
}
