package com.company.hospital.infrastructure.integrations.fhir;
import java.util.*; import org.springframework.stereotype.Component;
@Component public class LocalFhirProvider implements FhirProvider {public String name(){return "local";}public Map<String,Object> read(String type,String id){return Map.of("resourceType",type,"id",id);}public Map<String,Object> upsert(String type,Map<String,Object> resource){var copy=new HashMap<>(resource);copy.put("resourceType",type);return copy;}}
