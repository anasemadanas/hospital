package com.company.hospital.infrastructure.sms;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class NoopSmsGatewayTest {

    @Test
    void send_returnsAcceptedResult() {
        NoopSmsGateway gateway = new NoopSmsGateway();
        SmsSendRequest req = new SmsSendRequest("+1234567890", "hello", "corr-1");
        SmsSendResult res = gateway.send(req);

        assertNotNull(res);
        assertTrue(res.accepted());
        assertEquals("ACCEPTED", res.status());
        assertEquals("noop", res.providerMessageId());
        assertNull(res.errorMessage());
    }
}
