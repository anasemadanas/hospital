package com.company.hospital.cdss.service;

import com.company.hospital.cdss.model.DecisionRule;
import com.company.hospital.cdss.port.DecisionRuleRepositoryPort;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
public class CdssService {
    private final DecisionRuleRepositoryPort ruleRepo;

    public CdssService(DecisionRuleRepositoryPort ruleRepo) {
        this.ruleRepo = ruleRepo;
    }

    public DecisionRule addRule(String name, String expression, String outcome) {
        DecisionRule r = new DecisionRule(UUID.randomUUID().toString(), name, expression, outcome);
        return ruleRepo.save(r);
    }

    public List<DecisionRule> listRules() {
        return ruleRepo.findAll();
    }

    // Very small evaluator: if expression equals "always" then match
    public String evaluate(String patientContext) {
        for (DecisionRule r : ruleRepo.findAll()) {
            if ("always".equalsIgnoreCase(r.expression())) return r.outcome();
            // more sophisticated evaluation to be added later
        }
        return "no_decision";
    }
}
