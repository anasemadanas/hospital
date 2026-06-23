package com.company.hospital.application.services;

import com.company.hospital.api.responses.PageResponse;
import com.company.hospital.application.dto.EmrDtos.*;
import org.springframework.data.domain.Pageable;
import java.time.LocalDate;

public interface EmrService {
    MedicalRecordResponse getPatientRecord(Long patientId);
    VisitResponse createVisit(VisitRequest request);
    VisitResponse getVisit(Long id);
    PageResponse<VisitResponse> searchVisits(Long patientId, Long doctorId, LocalDate date, Long departmentId, Pageable pageable);
    DiagnosisResponse addDiagnosis(DiagnosisRequest request);
    DoctorNoteResponse addDoctorNote(DoctorNoteRequest request);
    VitalSignsResponse recordVitalSigns(VitalSignsRequest request);
    AllergyResponse addAllergy(AllergyRequest request);
    MedicalHistoryResponse addMedicalHistory(MedicalHistoryRequest request);
    PrescriptionResponse createPrescription(PrescriptionRequest request);
}

