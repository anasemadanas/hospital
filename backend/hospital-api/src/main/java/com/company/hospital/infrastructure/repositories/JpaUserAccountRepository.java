package com.company.hospital.infrastructure.repositories;

import com.company.hospital.domain.entities.UserAccount;
import com.company.hospital.domain.repositories.UserAccountRepositoryPort;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface JpaUserAccountRepository extends JpaRepository<UserAccount, Long>, UserAccountRepositoryPort {

    @Override
    @EntityGraph(attributePaths = {"userRoles", "userRoles.role", "userRoles.role.rolePermissions", "userRoles.role.rolePermissions.permission"})
    @Query("select u from UserAccount u where lower(u.username) = lower(:username) and u.active = true and u.deleted = false")
    Optional<UserAccount> findActiveByUsername(@Param("username") String username);

    @Override
    @EntityGraph(attributePaths = {"userRoles", "userRoles.role", "userRoles.role.rolePermissions", "userRoles.role.rolePermissions.permission"})
    @Query("select u from UserAccount u where u.id = :userId and u.active = true and u.deleted = false")
    Optional<UserAccount> findWithAuthoritiesById(@Param("userId") Long userId);
}
