package com.company.hospital.domain.repositories;

import com.company.hospital.domain.entities.UserAccount;

import java.util.Optional;

public interface UserAccountRepositoryPort {

    Optional<UserAccount> findActiveByUsername(String username);

    Optional<UserAccount> findWithAuthoritiesById(Long userId);
}
