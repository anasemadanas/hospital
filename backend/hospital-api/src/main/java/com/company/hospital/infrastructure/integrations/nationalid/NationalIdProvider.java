package com.company.hospital.infrastructure.integrations.nationalid;
public interface NationalIdProvider { String name(); NationalIdVerification verify(String nationalId); }
