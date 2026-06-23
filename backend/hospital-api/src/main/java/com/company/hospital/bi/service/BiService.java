package com.company.hospital.bi.service;

import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.Map;

@Service
public class BiService {
    public Map<String, Object> runReport(String name) {
        Map<String, Object> r = new HashMap<>();
        r.put("reportName", name);
        r.put("generatedAt", System.currentTimeMillis());
        r.put("rows", 0);
        return r;
    }
}
