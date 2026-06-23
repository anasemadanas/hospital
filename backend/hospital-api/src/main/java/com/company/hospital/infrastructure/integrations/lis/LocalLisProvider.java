package com.company.hospital.infrastructure.integrations.lis;
import java.util.*; import org.springframework.stereotype.Component;
@Component public class LocalLisProvider implements LisProvider {public String name(){return "local";}public String submitOrder(Map<String,Object> order){return "local-lis-order";}public Map<String,Object> retrieveResult(String id){return Map.of("externalOrderId",id,"status","PENDING");}}
