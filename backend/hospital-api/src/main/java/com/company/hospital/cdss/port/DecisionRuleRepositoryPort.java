package com.company.hospital.cdss.port;

import com.company.hospital.cdss.model.DecisionRule;
import java.util.List;
import java.util.Optional;

public interface DecisionRuleRepositoryPort {
    DecisionRule save(DecisionRule rule);
    Optional<DecisionRule> findById(String id);
    List<DecisionRule> findAll();
}
