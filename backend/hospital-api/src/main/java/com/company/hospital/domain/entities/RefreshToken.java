package com.company.hospital.domain.entities;

import com.company.hospital.domain.enums.RefreshTokenStatus;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.SequenceGenerator;
import jakarta.persistence.Table;

import java.time.Instant;

@Entity
@Table(name = "REFRESH_TOKEN")
public class RefreshToken extends AuditableEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "refresh_token_seq")
    @SequenceGenerator(name = "refresh_token_seq", sequenceName = "REFRESH_TOKEN_SEQ", allocationSize = 50)
    @Column(name = "REFRESH_TOKEN_ID")
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "USER_ID", nullable = false)
    private UserAccount userAccount;

    @Column(name = "TOKEN_HASH", nullable = false, unique = true, length = 255)
    private String tokenHash;

    @Column(name = "EXPIRES_AT", nullable = false)
    private Instant expiresAt;

    @Column(name = "REVOKED_AT")
    private Instant revokedAt;

    @Column(name = "REVOKE_REASON", length = 300)
    private String revokeReason;

    @Enumerated(EnumType.STRING)
    @Column(name = "STATUS", nullable = false, length = 30)
    private RefreshTokenStatus status = RefreshTokenStatus.ACTIVE;

    protected RefreshToken() {
    }

    public RefreshToken(UserAccount userAccount, String tokenHash, Instant expiresAt) {
        this.userAccount = userAccount;
        this.tokenHash = tokenHash;
        this.expiresAt = expiresAt;
    }

    public Long getId() {
        return id;
    }

    public UserAccount getUserAccount() {
        return userAccount;
    }

    public String getTokenHash() {
        return tokenHash;
    }

    public Instant getExpiresAt() {
        return expiresAt;
    }

    public RefreshTokenStatus getStatus() {
        return status;
    }

    public Instant getRevokedAt() {
        return revokedAt;
    }

    public String getRevokeReason() {
        return revokeReason;
    }

    public boolean isUsable() {
        return status == RefreshTokenStatus.ACTIVE && expiresAt.isAfter(Instant.now());
    }

    public void revoke(String reason) {
        this.status = RefreshTokenStatus.REVOKED;
        this.revokedAt = Instant.now();
        this.revokeReason = reason;
    }
}
