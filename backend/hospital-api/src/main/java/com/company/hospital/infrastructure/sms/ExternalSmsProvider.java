package com.company.hospital.infrastructure.sms;
/** Implement this adapter for a provider; credentials must be injected from environment-backed configuration. */
public abstract class ExternalSmsProvider implements SmsProvider { public abstract String name(); }
