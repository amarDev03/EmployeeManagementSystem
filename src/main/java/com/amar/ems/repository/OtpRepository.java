package com.amar.ems.repository;

import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;
import com.amar.ems.entity.PasswordResetOtp;

public interface OtpRepository extends JpaRepository<PasswordResetOtp, Long> {

    Optional<PasswordResetOtp> findByEmail(String email);

    Optional<PasswordResetOtp> findByEmailAndOtp(String email, String otp);
    
    void deleteByEmail(String email);
}