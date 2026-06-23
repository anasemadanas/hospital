package com.company.hospital.domain.repositories;

import com.company.hospital.domain.entities.CareEntities.*;
import com.company.hospital.domain.enums.CareEnums.*;
import org.springframework.data.domain.*;
import java.time.*;
import java.util.Optional;

public final class CareRepositoryPorts { private CareRepositoryPorts() {}
public interface WardRepositoryPort { Ward save(Ward e); Optional<Ward> findActiveById(Long id); Page<Ward> search(Long departmentId, Pageable p); boolean existsCode(String code, Long excludedId); }
public interface RoomRepositoryPort { Room save(Room e); Optional<Room> findActiveById(Long id); Page<Room> search(Long wardId, Pageable p); }
public interface BedRepositoryPort { Bed save(Bed e); Optional<Bed> findActiveById(Long id); Page<Bed> search(Long roomId, BedStatus status, Pageable p); }
public interface EmergencyVisitRepositoryPort { EmergencyVisit save(EmergencyVisit e); Optional<EmergencyVisit> findActiveById(Long id); Page<EmergencyVisit> search(Long patientId, Long departmentId, EmergencyStatus status, LocalDate date, Pageable p); Long nextNumber(); }
public interface TriageRecordRepositoryPort { TriageRecord save(TriageRecord e); }
public interface AdmissionRepositoryPort { Admission save(Admission e); Optional<Admission> findActiveById(Long id); Page<Admission> search(Long patientId, Long departmentId, AdmissionStatus status, LocalDate date, Pageable p); Long nextNumber(); }
public interface BedAssignmentRepositoryPort { BedAssignment save(BedAssignment e); Optional<BedAssignment> findActiveByAdmissionId(Long admissionId); boolean bedHasActiveAssignment(Long bedId); Page<BedAssignment> search(Long admissionId, Pageable p); }
public interface SurgeryRepositoryPort { Surgery save(Surgery e); Optional<Surgery> findActiveById(Long id); Page<Surgery> search(Long patientId, Long departmentId, SurgeryStatus status, LocalDate date, Pageable p); Long nextNumber(); }
public interface SurgeryTeamRepositoryPort { SurgeryTeam save(SurgeryTeam e); Page<SurgeryTeam> search(Long surgeryId, Pageable p); }
public interface MaternityCaseRepositoryPort { MaternityCase save(MaternityCase e); Optional<MaternityCase> findActiveById(Long id); Page<MaternityCase> search(Long patientId, Long departmentId, MaternityStatus status, LocalDate date, Pageable p); Long nextNumber(); }
public interface DeliveryRecordRepositoryPort { DeliveryRecord save(DeliveryRecord e); }
public interface EndoscopyProcedureRepositoryPort { EndoscopyProcedure save(EndoscopyProcedure e); Optional<EndoscopyProcedure> findActiveById(Long id); Page<EndoscopyProcedure> search(Long patientId, Long departmentId, EndoscopyStatus status, LocalDate date, Pageable p); Long nextNumber(); }
}

