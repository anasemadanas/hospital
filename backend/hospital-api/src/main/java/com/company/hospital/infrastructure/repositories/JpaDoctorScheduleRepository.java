package com.company.hospital.infrastructure.repositories;

import com.company.hospital.domain.entities.DoctorSchedule;
import com.company.hospital.domain.repositories.DoctorScheduleRepositoryPort;
import org.springframework.data.domain.*;
import org.springframework.data.jpa.repository.*;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import java.util.Optional;

@Repository
public interface JpaDoctorScheduleRepository extends JpaRepository<DoctorSchedule, Long>, DoctorScheduleRepositoryPort {
    @Query("select s from DoctorSchedule s where s.id=:id and s.deleted=false")
    Optional<DoctorSchedule> findActiveById(@Param("id") Long id);
    @Query("select s from DoctorSchedule s where s.deleted=false and (:doctorId is null or s.doctor.id=:doctorId) and (:clinicId is null or s.clinic.id=:clinicId)")
    Page<DoctorSchedule> search(@Param("doctorId") Long doctorId, @Param("clinicId") Long clinicId, Pageable pageable);
}

