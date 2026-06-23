package com.company.hospital.application.dto;

public record AuthResponse(
        TokenPairDto tokens,
        CurrentUserResponse user
) {
}

