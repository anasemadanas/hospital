package com.company.hospital.application.services;

import com.company.hospital.application.dto.AuthResponse;
import com.company.hospital.application.dto.LoginRequest;
import com.company.hospital.application.dto.RefreshTokenRequest;
import com.company.hospital.application.dto.TokenPairDto;

public interface AuthService {

    AuthResponse login(LoginRequest request);

    TokenPairDto refreshToken(RefreshTokenRequest request);

    void logout(String refreshToken);
}

