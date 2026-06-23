package com.company.hospital.infrastructure.email;
public record EmailSendRequest(String recipient,String subject,String body,String correlationId) {}
