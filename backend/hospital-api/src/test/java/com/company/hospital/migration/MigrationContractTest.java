package com.company.hospital.migration;
import org.junit.jupiter.api.Test; import java.nio.charset.StandardCharsets; import static org.assertj.core.api.Assertions.assertThat;
class MigrationContractTest { @Test void smsMigrationCreatesTemplateAndQueueIndex() throws Exception {try(var stream=getClass().getResourceAsStream("/db/migration/V12__sms_delivery_pipeline.sql")){String sql=new String(stream.readAllBytes(),StandardCharsets.UTF_8);assertThat(sql).contains("CREATE TABLE SMS_TEMPLATE","IX_SMS_DUE");}} }
