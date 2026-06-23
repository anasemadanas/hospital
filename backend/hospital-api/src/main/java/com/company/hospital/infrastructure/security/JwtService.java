package com.company.hospital.infrastructure.security;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.io.Decoders;
import io.jsonwebtoken.security.Keys;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.stereotype.Service;

import javax.crypto.SecretKey;
import java.time.Instant;
import java.util.Date;
import java.util.List;

@Service
public class JwtService {

    private final JwtProperties properties;
    private final SecretKey signingKey;

    public JwtService(JwtProperties properties) {
        this.properties = properties;
        this.signingKey = resolveSigningKey(properties.getSecret());
    }

    public String generateAccessToken(UserPrincipal principal) {
        Instant now = Instant.now();
        Instant expiresAt = now.plus(properties.getAccessTokenTtl());
        List<String> authorities = principal.getAuthorities()
                .stream()
                .map(GrantedAuthority::getAuthority)
                .toList();

        return Jwts.builder()
                .issuer(properties.getIssuer())
                .subject(principal.getUsername())
                .issuedAt(Date.from(now))
                .expiration(Date.from(expiresAt))
                .claim("userId", principal.getUserId())
                .claim("displayName", principal.getDisplayName())
                .claim("authorities", authorities)
                .signWith(signingKey)
                .compact();
    }

    public Claims parseClaims(String token) {
        return Jwts.parser()
                .verifyWith(signingKey)
                .requireIssuer(properties.getIssuer())
                .build()
                .parseSignedClaims(token)
                .getPayload();
    }

    public Instant getAccessTokenExpiry() {
        return Instant.now().plus(properties.getAccessTokenTtl());
    }

    private SecretKey resolveSigningKey(String secret) {
        if (secret.startsWith("base64:")) {
            return Keys.hmacShaKeyFor(Decoders.BASE64.decode(secret.substring("base64:".length())));
        }
        return Keys.hmacShaKeyFor(secret.getBytes());
    }
}

