package com.company.hospital.infrastructure.sms;

public interface SmsGateway {

    SmsSendResult send(SmsSendRequest request);
}

