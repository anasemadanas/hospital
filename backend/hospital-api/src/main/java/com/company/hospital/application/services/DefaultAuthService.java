package com.company.hospital.application.services;

import com.company.hospital.application.dto.AuthResponse;
import com.company.hospital.application.dto.CurrentUserResponse;
import com.company.hospital.application.dto.IssuedRefreshToken;
import com.company.hospital.application.dto.LoginRequest;
import com.company.hospital.application.dto.RefreshTokenRequest;
import com.company.hospital.application.dto.TokenPairDto;
import com.company.hospital.domain.entities.RefreshToken;
import com.company.hospital.domain.entities.UserAccount;
import com.company.hospital.domain.exceptions.BusinessException;
import com.company.hospital.domain.repositories.UserAccountRepositoryPort;
import com.company.hospital.infrastructure.security.JwtProperties;
import com.company.hospital.infrastructure.security.JwtService;
import com.company.hospital.infrastructure.security.Sha256TokenHasher;
import com.company.hospital.infrastructure.security.UserPrincipal;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.Instant;

@Service
public class DefaultAuthService implements AuthService {

    private final AuthenticationManager authenticationManager;
    private final JwtService jwtService;
    private final JwtProperties jwtProperties;
    private final RefreshTokenService refreshTokenService;
    private final UserAccountRepositoryPort userAccountRepository;
    private final CurrentUserService currentUserService;
    private final Sha256TokenHasher tokenHasher;

    public DefaultAuthService(
            AuthenticationManager authenticationManager,
            JwtService jwtService,
            JwtProperties jwtProperties,
            RefreshTokenService refreshTokenService,
            UserAccountRepositoryPort userAccountRepository,
            CurrentUserService currentUserService,
            Sha256TokenHasher tokenHasher
    ) {
        this.authenticationManager = authenticationManager;
        this.jwtService = jwtService;
        this.jwtProperties = jwtProperties;
        this.refreshTokenService = refreshTokenService;
        this.userAccountRepository = userAccountRepository;
        this.currentUserService = currentUserService;
        this.tokenHasher = tokenHasher;
    }

    @Override
    @Transactional
    public AuthResponse login(LoginRequest request) {
        Authentication authentication = authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(request.username(), request.password())
        );
        SecurityContextHolder.getContext().setAuthentication(authentication);
        UserPrincipal principal = (UserPrincipal) authentication.getPrincipal();
        UserAccount userAccount = userAccountRepository.findWithAuthoritiesById(principal.getUserId())
                .orElseThrow(() -> new BusinessException("AUTH_USER_NOT_FOUND", "Authenticated user could not be loaded."));

        TokenPairDto tokens = issueTokens(new UserPrincipal(userAccount));
        CurrentUserResponse currentUser = currentUserService.getCurrentUser();
        return new AuthResponse(tokens, currentUser);
    }

    @Override
    @Transactional
    public TokenPairDto refreshToken(RefreshTokenRequest request) {
        String tokenHash = tokenHasher.hash(request.refreshToken());
        RefreshToken existingToken = refreshTokenService.findValidToken(tokenHash)
                .orElseThrow(() -> new BusinessException("INVALID_REFRESH_TOKEN", "Refresh token is invalid or expired."));
        existingToken.revoke("ROTATED");

        Long userId = existingToken.getUserAccount().getId();
        UserAccount userAccount = userAccountRepository.findWithAuthoritiesById(userId)
                .orElseThrow(() -> new BusinessException("AUTH_USER_NOT_FOUND", "Authenticated user could not be loaded."));
        return issueTokens(new UserPrincipal(userAccount));
    }

    @Override
    @Transactional
    public void logout(String refreshToken) {
        refreshTokenService.revoke(tokenHasher.hash(refreshToken), "LOGOUT");
        SecurityContextHolder.clearContext();
    }

    private TokenPairDto issueTokens(UserPrincipal principal) {
        Instant refreshExpiresAt = Instant.now().plus(jwtProperties.getRefreshTokenTtl());
        UserAccount userAccount = userAccountRepository.findWithAuthoritiesById(principal.getUserId())
                .orElseThrow(() -> new BusinessException("AUTH_USER_NOT_FOUND", "Authenticated user could not be loaded."));
        IssuedRefreshToken issuedRefreshToken = refreshTokenService.issue(userAccount, refreshExpiresAt);
        return new TokenPairDto(
                jwtService.generateAccessToken(new UserPrincipal(userAccount)),
                issuedRefreshToken.rawToken(),
                jwtService.getAccessTokenExpiry(),
                issuedRefreshToken.expiresAt()
        );
    }
}

