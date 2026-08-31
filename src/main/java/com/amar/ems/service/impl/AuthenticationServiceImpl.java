package com.amar.ems.service.impl;

import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import com.amar.ems.dto.AuthenticationRequest;
import com.amar.ems.dto.AuthenticationResponse;
import com.amar.ems.dto.RefreshTokenRequest;
import com.amar.ems.dto.RefreshTokenResponse;
import com.amar.ems.dto.RegisterRequest;
import com.amar.ems.entity.User;
import com.amar.ems.exception.UsernameAlreadyExistsException;
import com.amar.ems.security.JwtService;
import com.amar.ems.service.AuthenticationService;
import com.amar.ems.service.UserService;

@Service
public class AuthenticationServiceImpl implements AuthenticationService {

    private final AuthenticationManager authenticationManager;
    private final JwtService jwtService;
    private final UserService userService;
    private final PasswordEncoder passwordEncoder;

    public AuthenticationServiceImpl(
            AuthenticationManager authenticationManager,
            JwtService jwtService,
            UserService userService,
            PasswordEncoder passwordEncoder) {

        this.authenticationManager = authenticationManager;
        this.jwtService = jwtService;
        this.userService = userService;
        this.passwordEncoder = passwordEncoder;
    }

    @Override
    public AuthenticationResponse authenticate(AuthenticationRequest request) {

        authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(
                        request.getUsername(),
                        request.getPassword()
                )
        );

        String accessToken = jwtService.generateToken(request.getUsername());

        String refreshToken = jwtService.generateToken(request.getUsername());

        return new AuthenticationResponse(accessToken, refreshToken);
    }

    @Override
    public String register(RegisterRequest request) {

        // Check username already exists
        if (userService.getUserByUsername(request.getUsername()) != null) {

            throw new UsernameAlreadyExistsException(
                    "Username already exists"
            );
        }

        // Create new user
        User user = new User();

        user.setName(request.getName());
        user.setUsername(request.getUsername());
        user.setEmail(request.getEmail());

        // Password will be stored in encrypted form
        user.setPassword(
                passwordEncoder.encode(request.getPassword())
        );

        // Every user registered from registration form
        // will automatically get USER role
        user.setRole("ROLE_USER");

        userService.saveUser(user);

        return "User registered successfully";
    }

    @Override
    public RefreshTokenResponse refreshToken(RefreshTokenRequest request) {

        String username =
                jwtService.extractUsername(request.getRefreshToken());

        String accessToken =
                jwtService.generateRefreshToken(username);

        return new RefreshTokenResponse(accessToken);
    }
}