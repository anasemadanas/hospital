package com.company.hospital.infrastructure.email;
import org.springframework.stereotype.Component;
@Component public class NoopEmailGateway implements EmailGateway { public EmailSendResult send(EmailSendRequest r){return new EmailSendResult(true,"noop-email-"+r.correlationId(),"SENT",null);} }
