package com.company.hospital.infrastructure.sms;
import com.company.hospital.application.services.SmsDeliveryService; import org.springframework.scheduling.annotation.Scheduled; import org.springframework.stereotype.Component;
@Component public class SmsQueueProcessor {private final SmsDeliveryService service;public SmsQueueProcessor(SmsDeliveryService s){service=s;}@Scheduled(fixedDelayString="${hospital.sms.queue-delay-ms:30000}") public void process(){service.processPending();}}
