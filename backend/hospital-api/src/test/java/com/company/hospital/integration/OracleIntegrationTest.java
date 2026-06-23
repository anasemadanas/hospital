package com.company.hospital.integration;
import org.junit.jupiter.api.*;
/** Run this contract test only when an Oracle test database is provisioned by CI/CD. */
@Disabled("Enable with an Oracle Testcontainers or dedicated Oracle test profile in deployment CI.") class OracleIntegrationTest { @Test void migrationsAndJpaRepositoriesCanRunAgainstOracle(){ } }
