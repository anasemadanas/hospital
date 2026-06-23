package com.company.hospital.infrastructure.integrations.lis;
import java.util.Map;
public interface LisProvider { String name(); String submitOrder(Map<String,Object> order); Map<String,Object> retrieveResult(String externalOrderId); }
