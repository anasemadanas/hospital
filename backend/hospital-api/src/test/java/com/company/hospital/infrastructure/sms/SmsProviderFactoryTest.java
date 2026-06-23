package com.company.hospital.infrastructure.sms;
import org.junit.jupiter.api.Test; import java.util.List; import static org.assertj.core.api.Assertions.assertThat;
class SmsProviderFactoryTest { @Test void selectsConfiguredLocalProvider(){var provider=new LocalSmsProvider();assertThat(new SmsProviderFactory(List.of(provider),"local").current()).isSameAs(provider);} }
