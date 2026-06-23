package com.company.hospital.cdss.service;

import com.company.hospital.cdss.infrastructure.InMemoryDecisionRuleRepository;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class CdssServiceTest {
    @Test
    void addAndEvaluateRule() {
        var repo = new InMemoryDecisionRuleRepository();
        var svc = new CdssService(repo);
        svc.addRule("Always Alert", "always", "alert_high");
        String outcome = svc.evaluate("any");
        assertEquals("alert_high", outcome);
    }
}
