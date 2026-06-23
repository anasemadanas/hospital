package com.company.hospital.infrastructure.integrations.hl7;

import com.company.hospital.domain.exceptions.BusinessException;
import java.time.*;

/** Minimal HL7 v2 envelope. Clinical segments remain payload owned by the calling workflow. */
public record Hl7Message(String messageType, String controlId, String sendingApplication, String receivingApplication, String payload) {
 public Hl7Message {
  if(messageType==null||!messageType.matches("(ADT|ORM|ORU|SIU)\\^[A-Z0-9_]+")) throw new BusinessException("INVALID_HL7_MESSAGE_TYPE","Use an HL7 v2 type such as ADT^A01, ORM^O01, ORU^R01, or SIU^S12.");
  if(controlId==null||controlId.isBlank()) throw new BusinessException("HL7_CONTROL_ID_REQUIRED","HL7 message control ID is required.");
  if(payload==null||payload.isBlank()) throw new BusinessException("HL7_PAYLOAD_REQUIRED","HL7 payload is required.");
 }
 public String wirePayload(){return payload.startsWith("MSH|")?payload:"MSH|^~\\&|"+sendingApplication+"||"+receivingApplication+"||"+Instant.now()+"||"+messageType+"|"+controlId+"|P|2.5\\r"+payload;}
}
