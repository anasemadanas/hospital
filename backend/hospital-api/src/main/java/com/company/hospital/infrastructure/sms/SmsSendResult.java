package com.company.hospital.infrastructure.sms;

public record SmsSendResult(
        boolean accepted,
        String providerMessageId,
        String status,
        String errorMessage
) {
}

