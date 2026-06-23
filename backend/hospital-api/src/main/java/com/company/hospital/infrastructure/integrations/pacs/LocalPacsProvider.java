package com.company.hospital.infrastructure.integrations.pacs;
import java.util.*; import org.springframework.stereotype.Component;
@Component public class LocalPacsProvider implements PacsProvider,PacsConnector {public String name(){return "local";}public List<ImageReference> findStudy(String uid){return List.of();}}
