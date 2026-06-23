package com.company.hospital.infrastructure.sms;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

@Component
public class NoopSmsGateway implements SmsGateway {

    private static final Logger log = LoggerFactory.getLogger(NoopSmsGateway.class);

    @Override
    public SmsSendResult send(SmsSendRequest request) {
        log.info("NOOP SMS recipient={} correlationId={}", request.recipientPhoneNumber(), request.correlationId());
        return new SmsSendResult(true, "noop", "ACCEPTED", null);
    }
}
