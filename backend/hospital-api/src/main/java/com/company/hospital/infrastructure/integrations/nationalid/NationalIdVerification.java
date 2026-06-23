package com.company.hospital.infrastructure.integrations.nationalid;
public record NationalIdVerification(boolean verified,String nationalId,String fullName,String error) {}
