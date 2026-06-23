package com.company.hospital.infrastructure.integrations.nationalid;
import org.springframework.stereotype.Component;
@Component public class LocalNationalIdProvider implements NationalIdProvider {public String name(){return "local";}public NationalIdVerification verify(String id){return new NationalIdVerification(false,id,null,"National ID provider is not configured.");}}
