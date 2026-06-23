package com.company.hospital.infrastructure.security;

import com.company.hospital.domain.entities.Permission;
import com.company.hospital.domain.entities.Role;
import com.company.hospital.domain.entities.RolePermission;
import com.company.hospital.domain.entities.UserAccount;
import com.company.hospital.domain.entities.UserRole;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

import java.util.Collection;
import java.util.HashSet;
import java.util.Set;

public class UserPrincipal implements UserDetails {

    private final Long userId;
    private final String username;
    private final String password;
    private final String displayName;
    private final boolean active;
    private final boolean accountLocked;
    private final Long departmentId;
    private final Set<GrantedAuthority> authorities;

    public UserPrincipal(UserAccount userAccount) {
        this.userId = userAccount.getId();
        this.username = userAccount.getUsername();
        this.password = userAccount.getPasswordHash();
        this.displayName = userAccount.getDisplayName();
        this.active = userAccount.isActive();
        this.accountLocked = userAccount.isAccountLocked();
        this.departmentId = userAccount.getDepartment() == null ? null : userAccount.getDepartment().getId();
        this.authorities = mapAuthorities(userAccount.getUserRoles());
    }

    private Set<GrantedAuthority> mapAuthorities(Set<UserRole> userRoles) {
        Set<GrantedAuthority> mapped = new HashSet<>();
        for (UserRole userRole : userRoles) {
            if (!userRole.isActive() || !userRole.getRole().isActive()) {
                continue;
            }
            Role role = userRole.getRole();
            mapped.add(new SimpleGrantedAuthority("ROLE_" + role.getCode()));
            for (RolePermission rolePermission : role.getRolePermissions()) {
                if (!rolePermission.isActive()) {
                    continue;
                }
                Permission permission = rolePermission.getPermission();
                mapped.add(new SimpleGrantedAuthority(permission.getCode()));
            }
        }
        return mapped;
    }

    public Long getUserId() {
        return userId;
    }

    public String getDisplayName() {
        return displayName;
    }
    public Long getDepartmentId() { return departmentId; }

    @Override
    public Collection<? extends GrantedAuthority> getAuthorities() {
        return authorities;
    }

    @Override
    public String getPassword() {
        return password;
    }

    @Override
    public String getUsername() {
        return username;
    }

    @Override
    public boolean isAccountNonExpired() {
        return active;
    }

    @Override
    public boolean isAccountNonLocked() {
        return !accountLocked;
    }

    @Override
    public boolean isCredentialsNonExpired() {
        return active;
    }

    @Override
    public boolean isEnabled() {
        return active;
    }
}
