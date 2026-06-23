package com.company.hospital.infrastructure.email;
public record EmailSendResult(boolean accepted,String providerMessageId,String status,String error) {}
