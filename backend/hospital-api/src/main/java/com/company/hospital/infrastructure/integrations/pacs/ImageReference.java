package com.company.hospital.infrastructure.integrations.pacs;
public record ImageReference(String studyUid,String seriesUid,String instanceUid,String retrieveUrl) {}
