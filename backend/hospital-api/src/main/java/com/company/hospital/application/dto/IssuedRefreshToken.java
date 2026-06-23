package com.company.hospital.application.dto;

import java.time.Instant;

public record IssuedRefreshToken(
        String rawToken,
        Instant expiresAt
) {
}

