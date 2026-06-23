package com.company.hospital.infrastructure.integrations.payment;
public record PaymentResult(boolean accepted,String transactionId,String status,String error) {}
