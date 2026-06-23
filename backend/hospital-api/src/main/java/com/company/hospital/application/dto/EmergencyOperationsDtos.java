package com.company.hospital.application.dto;
import jakarta.validation.constraints.*;
public final class EmergencyOperationsDtos {private EmergencyOperationsDtos(){}
 public record AmbulanceRequest(@NotBlank @Size(max=60)String vehicleCode,@NotBlank @Size(max=80)String registration){}
 public record LocationRequest(@NotBlank @Size(max=500)String location,@Pattern(regexp="AVAILABLE|DISPATCHED|EN_ROUTE|ON_SCENE|OUT_OF_SERVICE")String status){}
 public record CrewRequest(@NotNull Long staffId,@NotBlank @Pattern(regexp="DRIVER|PARAMEDIC|NURSE|DOCTOR|TECHNICIAN")String role){}
 public record DispatchRequest(@NotNull Long ambulanceId,Long patientId,@NotBlank @Size(max=500)String pickupLocation,@Size(max=500)String destination,@NotBlank @Pattern(regexp="LOW|NORMAL|HIGH|CRITICAL")String priority){}
 public record AlertRequest(@NotBlank @Pattern(regexp="CODE_BLUE|CODE_RED")String code,@NotBlank @Size(max=200)String location,@Size(max=1000)String message,@NotBlank @Size(max=180)String notificationRecipient){}
 public record Item(Long id,String code,String status,String detail){}
}
