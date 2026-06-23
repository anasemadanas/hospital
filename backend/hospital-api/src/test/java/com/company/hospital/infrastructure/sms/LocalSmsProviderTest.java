package com.company.hospital.infrastructure.sms;
import org.junit.jupiter.api.Test; import static org.assertj.core.api.Assertions.assertThat;
class LocalSmsProviderTest { @Test void acceptsDelivery(){var result=new LocalSmsProvider().send(new SmsSendRequest("+962700000000","test","1"));assertThat(result.accepted()).isTrue();assertThat(result.status()).isEqualTo("SENT");} }
