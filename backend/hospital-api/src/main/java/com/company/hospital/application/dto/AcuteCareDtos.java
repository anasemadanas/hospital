package com.company.hospital.application.dto;
import jakarta.validation.constraints.*;
import java.time.*;
public final class AcuteCareDtos { private AcuteCareDtos() {}
 public record WardRequest(@NotBlank String code,@NotBlank String name,@NotNull Long departmentId,String location){} public record RoomRequest(@NotNull Long wardId,@NotBlank String number,String type){} public record BedRequest(@NotNull Long roomId,@NotBlank String number){}
 public record EmergencyRequest(@NotNull Long patientId,@NotNull Long departmentId,Instant arrivalTime,String chiefComplaint){} public record TriageRequest(@NotNull Long emergencyVisitId,@Pattern(regexp="RESUSCITATION|EMERGENT|URGENT|LESS_URGENT|NON_URGENT") String priority,String notes){}
 public record AdmissionRequest(@NotNull Long patientId,@NotNull Long departmentId,Long emergencyVisitId,Long bedId){} public record BedAssignmentRequest(@NotNull Long admissionId,@NotNull Long bedId){} public record TransferRequest(@NotNull Long bedId){}
 public record SurgeryRequest(@NotNull Long patientId,@NotNull Long departmentId,@NotBlank String surgeryName,Instant scheduledAt,String details){} public record SurgeryDetailRequest(@NotBlank String details,@Pattern(regexp="SCHEDULED|IN_PROGRESS|COMPLETED|CANCELLED") String status){} public record SurgeryTeamRequest(@NotNull Long surgeryId,@NotNull Long staffId,@NotBlank String role){}
 public record MaternityRequest(@NotNull Long patientId,@NotNull Long departmentId,LocalDate admissionDate){} public record DeliveryRequest(@NotNull Long maternityCaseId,@Pattern(regexp="NORMAL|C_SECTION|ASSISTED") String deliveryType,Instant deliveredAt,String babyGender,Double babyWeight,String notes){}
 public record EndoscopyRequest(@NotNull Long patientId,@NotNull Long doctorId,@NotNull Long departmentId,@NotBlank String procedureType,Instant scheduledAt){} public record ResultRequest(@NotBlank String resultText){}
 public record ItemResponse(Long id,String number,Long patientId,Long departmentId,String status,Instant occurredAt,String details){} public record ResourceResponse(Long id,String code,String name,Long parentId,String status){}
}
