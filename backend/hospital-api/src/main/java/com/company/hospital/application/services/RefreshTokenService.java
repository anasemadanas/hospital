package com.company.hospital.application.services;

import com.company.hospital.domain.entities.RefreshToken;
import com.company.hospital.domain.entities.UserAccount;
import com.company.hospital.application.dto.IssuedRefreshToken;

import java.time.Instant;
import java.util.Optional;

public interface RefreshTokenService {

    RefreshToken create(UserAccount userAccount, Instant expiresAt);

    IssuedRefreshToken issue(UserAccount userAccount, Instant expiresAt);

    Optional<RefreshToken> findValidToken(String tokenHash);

    void revoke(String tokenHash, String reason);
}
