package com.company.hospital.application.dto;

import com.company.hospital.domain.enums.CareEnums.*;
import jakarta.validation.constraints.*;
import java.time.*;

public final class CareDtos { private CareDtos() {}
public record WardRequest(@NotBlank String wardCode,@NotBlank String wardName,@NotNull Long departmentId,String location,boolean active){}
public record WardResponse(Long id,String wardCode,String wardName,Long departmentId,String departmentName,String location,boolean active){}
public record RoomRequest(@NotNull Long wardId,@NotBlank String roomNumber,String roomType,boolean active){}
public record RoomResponse(Long id,Long wardId,String wardName,String roomNumber,String roomType,boolean active){}
public record BedRequest(@NotNull Long roomId,@NotBlank String bedNumber,BedStatus status){}
public record BedResponse(Long id,Long roomId,String roomNumber,String bedNumber,BedStatus status){}
public record EmergencyVisitRequest(@NotNull Long patientId,@NotNull Long departmentId,@Size(max=1000) String chiefComplaint){}
public record EmergencyVisitResponse(Long id,String emergencyNumber,Long patientId,String patientName,Long departmentId,String departmentName,Instant arrivalTime,EmergencyStatus status,String chiefComplaint){}
public record TriageRequest(@NotNull Long emergencyVisitId,@NotNull EmergencyPriority priority,@Size(max=1000) String notes){}
public record TriageResponse(Long id,Long emergencyVisitId,EmergencyPriority priority,String notes,Instant recordedAt){}
public record AdmissionRequest(@NotNull Long patientId,@NotNull Long departmentId,@NotNull Long bedId){}
public record AdmissionResponse(Long id,String admissionNumber,Long patientId,String patientName,Long departmentId,String departmentName,Instant admittedAt,Instant dischargedAt,AdmissionStatus status){}
public record BedAssignmentResponse(Long id,Long admissionId,Long bedId,String bedNumber,Instant assignedAt,Instant releasedAt,boolean active){}
public record TransferRequest(@NotNull Long newBedId){}
public record SurgeryRequest(@NotNull Long patientId,@NotNull Long departmentId,@NotBlank String surgeryName,Instant scheduledAt){}
public record SurgeryRecordRequest(@Size(max=4000) String details,@NotNull SurgeryStatus status){}
public record SurgeryResponse(Long id,String surgeryNumber,Long patientId,String patientName,Long departmentId,String departmentName,String surgeryName,Instant scheduledAt,String details,SurgeryStatus status){}
public record SurgeryTeamRequest(@NotNull Long surgeryId,@NotNull Long staffId,@NotBlank String teamRole){}
public record SurgeryTeamResponse(Long id,Long surgeryId,Long staffId,String staffName,String teamRole){}
public record MaternityCaseRequest(@NotNull Long patientId,@NotNull Long departmentId){}
public record MaternityCaseResponse(Long id,String caseNumber,Long patientId,String patientName,Long departmentId,String departmentName,LocalDate admissionDate,MaternityStatus status){}
public record DeliveryRecordRequest(@NotNull Long maternityCaseId,@NotNull DeliveryType deliveryType,String babyGender,Double babyWeight,String notes){}
public record DeliveryRecordResponse(Long id,Long maternityCaseId,DeliveryType deliveryType,Instant deliveredAt,String babyGender,Double babyWeight,String notes){}
public record EndoscopyRequest(@NotNull Long patientId,@NotNull Long doctorId,@NotNull Long departmentId,@NotBlank String procedureType,Instant scheduledAt){}
public record EndoscopyResultRequest(@NotBlank @Size(max=4000) String resultText){}
public record EndoscopyResponse(Long id,String procedureNumber,Long patientId,String patientName,Long doctorId,String doctorName,Long departmentId,String departmentName,String procedureType,Instant scheduledAt,String resultText,EndoscopyStatus status){}
}

