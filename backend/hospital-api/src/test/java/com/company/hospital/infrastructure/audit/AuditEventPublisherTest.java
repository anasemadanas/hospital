package com.company.hospital.infrastructure.audit;
import com.company.hospital.domain.entities.PlatformEntities.AuditLog; import com.company.hospital.infrastructure.repositories.JpaPlatformRepositories.Audits; import org.junit.jupiter.api.*; import org.mockito.*; import static org.mockito.Mockito.*;
class AuditEventPublisherTest { @Test void persistsAuditEvent(){Audits audits=mock(Audits.class);new AuditEventPublisher(audits).publish("SMS","SENT","SmsMessage","42");verify(audits).save(any(AuditLog.class));} }
