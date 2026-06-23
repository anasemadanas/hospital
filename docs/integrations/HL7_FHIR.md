# HL7 and FHIR

`Hl7Provider` is the transport boundary for HL7 v2 messages and acknowledgements. Map ADT, ORM, ORU, and SIU messages in application services—not controllers—and retain message-control IDs for replay protection.

`FhirProvider` supports resource read/upsert boundaries. Future implementations should use versioned R4 resources, OAuth2/SMART-on-FHIR where applicable, validation against published profiles, and transaction bundles for linked writes.

## Implemented foundation

The integration API records every outbound attempt in `HEALTHCARE_MESSAGE_LOG`, including standard, type, control/correlation ID, status, attempt count, acknowledgement reference, error, and next retry time. `Hl7Message` validates the ADT, ORM, ORU, and SIU v2 message envelope; `FhirResource` currently permits a small R4 foundation set: Patient, Practitioner, Appointment, Encounter, Observation, DiagnosticReport, MedicationRequest, and ServiceRequest.

Provider selection is environment-driven (`HL7_PROVIDER`, `FHIR_PROVIDER`). The only included provider is `local`, which is a non-network placeholder. Message content remains an external `payloadReference`; a production adapter must resolve it from approved encrypted storage. Do not record provider credentials or raw protected health information in logs.
