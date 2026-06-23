package com.company.hospital.application.services;

import com.company.hospital.api.responses.PageResponse;
import com.company.hospital.application.dto.CareDtos.*;
import com.company.hospital.domain.enums.CareEnums.*;
import org.springframework.data.domain.Pageable;
import java.time.LocalDate;

public interface CareService {
    WardResponse createWard(WardRequest r); WardResponse updateWard(Long id, WardRequest r); PageResponse<WardResponse> searchWards(Long departmentId, Pageable p);
    RoomResponse createRoom(RoomRequest r); RoomResponse updateRoom(Long id, RoomRequest r); PageResponse<RoomResponse> searchRooms(Long wardId, Pageable p);
    BedResponse createBed(BedRequest r); BedResponse updateBed(Long id, BedRequest r); PageResponse<BedResponse> searchBeds(Long roomId, BedStatus status, Pageable p);
    EmergencyVisitResponse registerEmergencyVisit(EmergencyVisitRequest r); PageResponse<EmergencyVisitResponse> searchEmergencyVisits(Long patientId, Long departmentId, EmergencyStatus status, LocalDate date, Pageable p);
    TriageResponse recordTriage(TriageRequest r);
    AdmissionResponse admitPatient(AdmissionRequest r); PageResponse<AdmissionResponse> searchAdmissions(Long patientId, Long departmentId, AdmissionStatus status, LocalDate date, Pageable p);
    BedAssignmentResponse transferPatient(Long admissionId, TransferRequest r); AdmissionResponse dischargePatient(Long admissionId); PageResponse<BedAssignmentResponse> searchBedAssignments(Long admissionId, Pageable p);
    SurgeryResponse createSurgery(SurgeryRequest r); SurgeryResponse recordSurgery(Long id, SurgeryRecordRequest r); PageResponse<SurgeryResponse> searchSurgeries(Long patientId, Long departmentId, SurgeryStatus status, LocalDate date, Pageable p);
    SurgeryTeamResponse assignSurgeryTeam(SurgeryTeamRequest r); PageResponse<SurgeryTeamResponse> searchSurgeryTeam(Long surgeryId, Pageable p);
    MaternityCaseResponse createMaternityCase(MaternityCaseRequest r); PageResponse<MaternityCaseResponse> searchMaternityCases(Long patientId, Long departmentId, MaternityStatus status, LocalDate date, Pageable p);
    DeliveryRecordResponse recordDelivery(DeliveryRecordRequest r);
    EndoscopyResponse createEndoscopy(EndoscopyRequest r); EndoscopyResponse recordEndoscopyResult(Long id, EndoscopyResultRequest r); PageResponse<EndoscopyResponse> searchEndoscopyProcedures(Long patientId, Long departmentId, EndoscopyStatus status, LocalDate date, Pageable p);
}
