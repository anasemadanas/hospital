package com.company.hospital.infrastructure.sms;
import org.slf4j.*; import org.springframework.stereotype.Component;
@Component public class LocalSmsProvider implements SmsProvider {private static final Logger log=LoggerFactory.getLogger(LocalSmsProvider.class);public String name(){return "local";}public SmsSendResult send(SmsSendRequest r){log.info("Local SMS accepted recipient={} correlationId={}",r.recipientPhoneNumber(),r.correlationId());return new SmsSendResult(true,"local-"+r.correlationId(),"SENT",null);}}
