package com.company.hospital.migration;

import org.junit.jupiter.api.Test;

import java.nio.charset.StandardCharsets;

import static org.assertj.core.api.Assertions.assertThat;

class BloodBankMigrationContractTest {
    @Test
    void bloodBankMigrationContainsRequiredTables() throws Exception {
        try (var stream = getClass().getResourceAsStream("/db/migration/V26__blood_bank_workflow.sql")) {
            String sql = new String(stream.readAllBytes(), StandardCharsets.UTF_8);
            assertThat(sql).contains("CREATE TABLE BLOOD_DONOR", "CREATE TABLE BLOOD_REQUEST", "CREATE TABLE BLOOD_CROSS_MATCH", "CREATE TABLE BLOOD_TRANSFUSION");
        }
    }
}
