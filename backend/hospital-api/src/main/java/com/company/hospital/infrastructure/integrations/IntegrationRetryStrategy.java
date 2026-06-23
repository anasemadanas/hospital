package com.company.hospital.infrastructure.integrations;
import java.time.Duration;
public interface IntegrationRetryStrategy { boolean shouldRetry(int attempt,Throwable failure); Duration nextDelay(int attempt); }
