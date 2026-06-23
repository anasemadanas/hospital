package com.company.hospital;

import com.company.hospital.infrastructure.config.HospitalApiProperties;
import com.company.hospital.infrastructure.security.JwtProperties;
import com.company.hospital.infrastructure.config.IntegrationProperties;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.scheduling.annotation.EnableScheduling;

@SpringBootApplication
@EnableScheduling
@EnableConfigurationProperties({HospitalApiProperties.class, JwtProperties.class, IntegrationProperties.class})
public class HospitalApiApplication {

    public static void main(String[] args) {
        SpringApplication.run(HospitalApiApplication.class, args);
    }
}
