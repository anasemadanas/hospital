package com.company.hospital.infrastructure.integrations;
import java.time.Duration; import org.springframework.stereotype.Component;
@Component public class ExponentialBackoffRetryStrategy implements IntegrationRetryStrategy {public boolean shouldRetry(int attempt,Throwable failure){return attempt<3;}public Duration nextDelay(int attempt){return Duration.ofSeconds(1L<<Math.min(attempt,5));}}
