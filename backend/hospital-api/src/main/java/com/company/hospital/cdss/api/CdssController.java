package com.company.hospital.cdss.api;

import com.company.hospital.cdss.model.DecisionRule;
import com.company.hospital.cdss.service.CdssService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/cdss")
public class CdssController {
    private final CdssService service;

    public CdssController(CdssService service) { this.service = service; }

    record CreateRuleReq(String name, String expression, String outcome) {}

    @PostMapping("/rules")
    public ResponseEntity<DecisionRule> createRule(@RequestBody CreateRuleReq req) {
        return ResponseEntity.ok(service.addRule(req.name(), req.expression(), req.outcome()));
    }

    @GetMapping("/rules")
    public ResponseEntity<List<DecisionRule>> listRules() {
        return ResponseEntity.ok(service.listRules());
    }

    @PostMapping("/evaluate")
    public ResponseEntity<String> evaluate(@RequestBody String context) {
        return ResponseEntity.ok(service.evaluate(context));
    }
}
