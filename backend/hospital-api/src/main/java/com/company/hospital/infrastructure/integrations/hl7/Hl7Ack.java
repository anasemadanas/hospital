package com.company.hospital.infrastructure.integrations.hl7;
public record Hl7Ack(boolean accepted,String controlId,String status,String error) {}
