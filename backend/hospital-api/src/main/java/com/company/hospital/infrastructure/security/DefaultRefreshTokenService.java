package com.company.hospital.infrastructure.security;

import com.company.hospital.application.services.RefreshTokenService;
import com.company.hospital.application.dto.IssuedRefreshToken;
import com.company.hospital.domain.entities.RefreshToken;
import com.company.hospital.domain.entities.UserAccount;
import com.company.hospital.domain.repositories.RefreshTokenRepositoryPort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.Instant;
import java.util.Optional;

@Service
public class DefaultRefreshTokenService implements RefreshTokenService {

    private final RefreshTokenRepositoryPort refreshTokenRepository;
    private final Sha256TokenHasher tokenHasher;
    private final SecureRefreshTokenGenerator tokenGenerator;

    public DefaultRefreshTokenService(
            RefreshTokenRepositoryPort refreshTokenRepository,
            Sha256TokenHasher tokenHasher,
            SecureRefreshTokenGenerator tokenGenerator
    ) {
        this.refreshTokenRepository = refreshTokenRepository;
        this.tokenHasher = tokenHasher;
        this.tokenGenerator = tokenGenerator;
    }

    @Override
    @Transactional
    public RefreshToken create(UserAccount userAccount, Instant expiresAt) {
        String rawToken = tokenGenerator.generate();
        RefreshToken refreshToken = new RefreshToken(userAccount, tokenHasher.hash(rawToken), expiresAt);
        return refreshTokenRepository.save(refreshToken);
    }

    @Override
    @Transactional
    public IssuedRefreshToken issue(UserAccount userAccount, Instant expiresAt) {
        String rawToken = tokenGenerator.generate();
        RefreshToken refreshToken = refreshTokenRepository.save(new RefreshToken(userAccount, tokenHasher.hash(rawToken), expiresAt));
        return new IssuedRefreshToken(rawToken, refreshToken.getExpiresAt());
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<RefreshToken> findValidToken(String tokenHash) {
        return refreshTokenRepository.findByTokenHash(tokenHash).filter(RefreshToken::isUsable);
    }

    @Override
    @Transactional
    public void revoke(String tokenHash, String reason) {
        refreshTokenRepository.findByTokenHash(tokenHash).ifPresent(token -> {
            token.revoke(reason);
            refreshTokenRepository.save(token);
        });
    }
}
