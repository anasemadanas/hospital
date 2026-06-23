package com.company.hospital.infrastructure.audit;

import com.company.hospital.domain.entities.PlatformEntities.AuditLog;
import com.company.hospital.infrastructure.repositories.JpaPlatformRepositories.Audits;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;

@Component
public class AuditEventPublisher {

    private final Audits audits;
    public AuditEventPublisher(Audits audits) { this.audits = audits; }

    public void publish(String module, String action, String entityName, String entityId) {
        String actor = SecurityContextHolder.getContext().getAuthentication() == null ? "system" : SecurityContextHolder.getContext().getAuthentication().getName();
        audits.save(new AuditLog(module, action, entityName, entityId, actor, null));
    }
}
