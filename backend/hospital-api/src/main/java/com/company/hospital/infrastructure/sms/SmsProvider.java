package com.company.hospital.infrastructure.sms;
public interface SmsProvider { String name(); SmsSendResult send(SmsSendRequest request); }
