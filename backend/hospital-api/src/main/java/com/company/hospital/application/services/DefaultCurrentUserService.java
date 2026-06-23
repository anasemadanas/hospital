package com.company.hospital.application.services;

import com.company.hospital.application.dto.CurrentUserResponse;
import com.company.hospital.infrastructure.security.UserPrincipal;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import java.util.Set;
import java.util.stream.Collectors;

@Service
public class DefaultCurrentUserService implements CurrentUserService {

    @Override
    public CurrentUserResponse getCurrentUser() {
        UserPrincipal principal = requirePrincipal();
        Set<String> roles = principal.getAuthorities()
                .stream()
                .map(GrantedAuthority::getAuthority)
                .filter(authority -> authority.startsWith("ROLE_"))
                .map(authority -> authority.substring("ROLE_".length()))
                .collect(Collectors.toSet());
        Set<String> permissions = principal.getAuthorities()
                .stream()
                .map(GrantedAuthority::getAuthority)
                .filter(authority -> !authority.startsWith("ROLE_"))
                .collect(Collectors.toSet());

        return new CurrentUserResponse(
                principal.getUserId(),
                principal.getUsername(),
                principal.getDisplayName(),
                roles,
                permissions
        );
    }

    @Override
    public String getCurrentUsername() {
        return requirePrincipal().getUsername();
    }

    private UserPrincipal requirePrincipal() {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        if (authentication == null || !(authentication.getPrincipal() instanceof UserPrincipal principal)) {
            throw new IllegalStateException("No authenticated user is available.");
        }
        return principal;
    }
}

