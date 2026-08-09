package com.amar.ems.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import com.amar.ems.dto.AuthenticationRequest;
import com.amar.ems.dto.AuthenticationResponse;
import com.amar.ems.dto.RefreshTokenRequest;
import com.amar.ems.dto.RefreshTokenResponse;
import com.amar.ems.dto.RegisterRequest;
import com.amar.ems.service.AuthenticationService;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    private final AuthenticationService authenticationService;

    public AuthController(AuthenticationService authenticationService) {
    	
        this.authenticationService = authenticationService;
    }

    @PostMapping("/login")
    public ResponseEntity<AuthenticationResponse> login(@RequestBody AuthenticationRequest request) {

        return ResponseEntity.ok(authenticationService.authenticate(request));
    }
    
    @PostMapping("/register")
    public ResponseEntity<String> register(@RequestBody RegisterRequest request){
    	
    	return ResponseEntity.ok(authenticationService.register(request));
    }
    
    @PostMapping("/refresh")
    public ResponseEntity<RefreshTokenResponse>refreshToken(@RequestBody RefreshTokenRequest request){
    	
    	return ResponseEntity.ok(authenticationService.refreshToken(request));
    }
}