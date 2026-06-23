package com.company.hospital.infrastructure.integrations.insurance;
import java.util.*; import org.springframework.stereotype.Component;
@Component public class LocalInsuranceProvider implements InsuranceProvider {public String name(){return "local";}public Map<String,Object> verifyCoverage(String policy){return Map.of("policyNumber",policy,"verified",false);}public String submitClaim(Map<String,Object> claim){return "local-claim";}}
