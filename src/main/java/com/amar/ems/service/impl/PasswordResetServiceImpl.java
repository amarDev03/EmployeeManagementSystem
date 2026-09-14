package com.amar.ems.service.impl;

import java.time.LocalDateTime;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import com.amar.ems.entity.PasswordResetOtp;
import com.amar.ems.entity.User;
import com.amar.ems.repository.OtpRepository;
import com.amar.ems.repository.UserRepository;
import com.amar.ems.service.EmailService;
import com.amar.ems.service.PasswordResetService;

@Service
public class PasswordResetServiceImpl implements PasswordResetService {

    private final OtpRepository otpRepository;
    private final UserRepository userRepository;
    private final EmailService emailService;
    private final PasswordEncoder passwordEncoder;

    public PasswordResetServiceImpl(
    		
            OtpRepository otpRepository,
            UserRepository userRepository,
            EmailService emailService,
            PasswordEncoder passwordEncoder) {

        this.otpRepository = otpRepository;
        this.userRepository = userRepository;
        this.emailService = emailService;
        this.passwordEncoder = passwordEncoder;
    }

    @Override
    public void sendOtp(String email) {

        User user = userRepository.findByEmail(email)
        		
                .orElseThrow(() -> new RuntimeException("User not found with email: " + email));

        String otp = String.valueOf((int) (100000 + Math.random() * 900000));

        PasswordResetOtp passwordResetOtp = otpRepository.findByEmail(email)
        		
                 .orElse(new PasswordResetOtp());

        passwordResetOtp.setEmail(user.getEmail());
        passwordResetOtp.setOtp(otp);

        passwordResetOtp.setExpiryTime(LocalDateTime.now().plusMinutes(10));

        passwordResetOtp.setVerified(false);

        otpRepository.save(passwordResetOtp);

        emailService.sendEmail(user.getEmail(),"Password Reset OTP","Your OTP is: " + otp + "\n\nThis OTP is valid for 10 minutes.");
    }

    @Override
    public boolean verifyOtp(String email, String otp) {

        PasswordResetOtp passwordResetOtp = otpRepository.findByEmailAndOtp(email, otp)
        		
                     .orElseThrow(() -> new RuntimeException("Invalid OTP"));

        if (passwordResetOtp.getExpiryTime() == null || passwordResetOtp.getExpiryTime()
        		
                     .isBefore(LocalDateTime.now())) {

            otpRepository.delete(passwordResetOtp);

            throw new RuntimeException("OTP has expired");
        }

        passwordResetOtp.setVerified(true);

        otpRepository.save(passwordResetOtp);

        return true;
    }

    @Override
    public void resetPassword(String email, String newPassword) {

        User user = userRepository.findByEmail(email)
        		
                .orElseThrow(() -> new RuntimeException("User not found"));

        PasswordResetOtp passwordResetOtp = otpRepository.findByEmail(email)
        		
                        .orElseThrow(() -> new RuntimeException("Please verify OTP first"));

        if (!passwordResetOtp.isVerified()) {

            throw new RuntimeException("Please verify OTP first");
        }

        if (passwordResetOtp.getExpiryTime() == null || passwordResetOtp.getExpiryTime()
        		
                        .isBefore(LocalDateTime.now())) {

            otpRepository.delete(passwordResetOtp);

            throw new RuntimeException("OTP has expired");
        }

        user.setPassword(passwordEncoder.encode(newPassword));

        userRepository.save(user);

        otpRepository.delete(passwordResetOtp);
    }
}