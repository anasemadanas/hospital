package com.company.hospital.infrastructure.integrations.pacs;
import java.util.*;
/** Vendor-neutral PACS/DICOMweb boundary; implementations must return metadata/retrieval references only. */
public interface PacsConnector {String name(); List<ImageReference> findStudy(String studyInstanceUid);}
