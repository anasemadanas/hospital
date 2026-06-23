package com.company.hospital.infrastructure.integrations;
import org.slf4j.*; import org.springframework.stereotype.Component;
@Component public class IntegrationErrorLogger {private static final Logger log=LoggerFactory.getLogger(IntegrationErrorLogger.class);public void error(IntegrationFailure f){log.error("integration={} operation={} correlationId={} message={}",f.integration(),f.operation(),f.correlationId(),f.message(),f.cause());}}
