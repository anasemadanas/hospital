package com.company.hospital.infrastructure.sms;

public record SmsSendRequest(
        String recipientPhoneNumber,
        String message,
        String correlationId
) {
}

