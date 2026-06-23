package com.company.hospital.infrastructure.repositories;

import com.company.hospital.domain.entities.RefreshToken;
import com.company.hospital.domain.repositories.RefreshTokenRepositoryPort;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface JpaRefreshTokenRepository extends JpaRepository<RefreshToken, Long>, RefreshTokenRepositoryPort {

    @Override
    Optional<RefreshToken> findByTokenHash(String tokenHash);
}

