package com.amar.ems.service;

import com.amar.ems.dto.AuthenticationRequest;
import com.amar.ems.dto.AuthenticationResponse;
import com.amar.ems.dto.RefreshTokenRequest;
import com.amar.ems.dto.RefreshTokenResponse;
import com.amar.ems.dto.RegisterRequest;

public interface AuthenticationService {

    AuthenticationResponse authenticate(AuthenticationRequest request);
    
    String register(RegisterRequest request);
    
    RefreshTokenResponse refreshToken(RefreshTokenRequest request);

}