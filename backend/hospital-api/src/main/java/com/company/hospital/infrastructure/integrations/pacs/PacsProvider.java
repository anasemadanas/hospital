package com.company.hospital.infrastructure.integrations.pacs;
import java.util.List;
public interface PacsProvider { String name(); List<ImageReference> findStudy(String studyUid); }
