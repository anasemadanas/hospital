package com.company.hospital.infrastructure.integrations.fhir;
import java.util.Map;
public interface FhirProvider { String name(); Map<String,Object> read(String resourceType,String id); Map<String,Object> upsert(String resourceType,Map<String,Object> resource); }
