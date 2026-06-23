package com.company.hospital.infrastructure.integrations.hl7;
import org.springframework.stereotype.Component;
@Component public class LocalHl7Provider implements Hl7Provider {public String name(){return "local";}public Hl7Ack send(String message,String correlationId){return new Hl7Ack(true,correlationId,"AA",null);}}
