package com.company.hospital.infrastructure.security;
import org.junit.jupiter.api.*; import java.time.Instant; import static org.assertj.core.api.Assertions.*;
class JwtServiceTest { @Test void exposesFutureAccessExpiry(){JwtService service=new JwtService(new JwtProperties());assertThat(service.getAccessTokenExpiry()).isAfter(Instant.now());}@Test void rejectsMalformedToken(){assertThatThrownBy(()->new JwtService(new JwtProperties()).parseClaims("not-a-token")).isInstanceOf(Exception.class);} }
