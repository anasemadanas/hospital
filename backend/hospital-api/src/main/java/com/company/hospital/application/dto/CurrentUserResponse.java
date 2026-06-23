package com.company.hospital.application.dto;

import java.util.Set;

public record CurrentUserResponse(
        Long id,
        String username,
        String displayName,
        Set<String> roles,
        Set<String> permissions
) {
}

