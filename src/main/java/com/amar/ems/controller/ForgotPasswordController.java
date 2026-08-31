package com.amar.ems.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.amar.ems.service.PasswordResetService;

@RestController
@RequestMapping("/api/password")
public class ForgotPasswordController {

    private final PasswordResetService passwordResetService;

    public ForgotPasswordController(
            PasswordResetService passwordResetService) {

        this.passwordResetService = passwordResetService;
    }

    @PostMapping("/send-otp")
    public ResponseEntity<String> sendOtp(
            @RequestParam String email) {

        passwordResetService.sendOtp(email);

        return ResponseEntity.ok("OTP sent successfully");
    }

    @PostMapping("/verify-otp")
    public ResponseEntity<String> verifyOtp(
            @RequestParam String email,
            @RequestParam String otp) {

        boolean isValid =
                passwordResetService.verifyOtp(email, otp);

        if (isValid) {
            return ResponseEntity.ok(
                    "OTP Verified Successfully");
        }

        return ResponseEntity.badRequest()
                .body("Invalid OTP");
    }

    @PostMapping("/reset-password")
    public ResponseEntity<String> resetPassword(
            @RequestParam String email,
            @RequestParam String newPassword) {

        passwordResetService.resetPassword(
                email,
                newPassword);

        return ResponseEntity.ok(
                "Password Reset Successfully");
    }
}