package com.company.hospital.infrastructure.integrations;
public record IntegrationFailure(String integration,String operation,String correlationId,String message,Throwable cause) {}
