package com.company.hospital.infrastructure.security;

import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Service;

@Service("rbac")
public class RbacAuthorizationService {

    public boolean hasPermission(Authentication authentication, String permission) {
        if (authentication == null || !authentication.isAuthenticated()) {
            return false;
        }
        return authentication.getAuthorities()
                .stream()
                .anyMatch(authority -> authority.getAuthority().equals(permission));
    }

    public boolean hasRole(Authentication authentication, String roleCode) {
        if (authentication == null || !authentication.isAuthenticated()) {
            return false;
        }
        String expected = "ROLE_" + roleCode;
        return authentication.getAuthorities()
                .stream()
                .anyMatch(authority -> authority.getAuthority().equals(expected));
    }

    public boolean hasDepartmentPermission(Authentication authentication, String permission, Long departmentId) {
        if (!hasPermission(authentication, permission)) return false;
        if (hasRole(authentication, "SUPER_ADMIN")) return true;
        if (!(authentication.getPrincipal() instanceof UserPrincipal principal)) return false;
        return departmentId != null && departmentId.equals(principal.getDepartmentId());
    }
}
