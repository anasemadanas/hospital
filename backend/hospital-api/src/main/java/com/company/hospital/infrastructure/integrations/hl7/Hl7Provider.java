package com.company.hospital.infrastructure.integrations.hl7;
public interface Hl7Provider { String name(); Hl7Ack send(String message,String correlationId); }
