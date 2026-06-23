package com.company.hospital.infrastructure.integrations.insurance;
import java.util.Map;
public interface InsuranceProvider { String name(); Map<String,Object> verifyCoverage(String policyNumber); String submitClaim(Map<String,Object> claim); }
