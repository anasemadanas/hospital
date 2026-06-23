package com.company.hospital.cdss.infrastructure;

import com.company.hospital.cdss.model.DecisionRule;
import com.company.hospital.cdss.port.DecisionRuleRepositoryPort;
import org.springframework.stereotype.Component;

import java.util.*;

@Component
public class InMemoryDecisionRuleRepository implements DecisionRuleRepositoryPort {
    private final Map<String, DecisionRule> store = new LinkedHashMap<>();

    @Override
    public DecisionRule save(DecisionRule rule) {
        store.put(rule.id(), rule);
        return rule;
    }

    @Override
    public Optional<DecisionRule> findById(String id) {
        return Optional.ofNullable(store.get(id));
    }

    @Override
    public List<DecisionRule> findAll() {
        return new ArrayList<>(store.values());
    }
}
