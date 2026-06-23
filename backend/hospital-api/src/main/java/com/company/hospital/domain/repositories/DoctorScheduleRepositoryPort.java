package com.company.hospital.domain.repositories;

import com.company.hospital.domain.entities.DoctorSchedule;
import org.springframework.data.domain.*;
import java.util.Optional;

public interface DoctorScheduleRepositoryPort { DoctorSchedule save(DoctorSchedule schedule); Optional<DoctorSchedule> findActiveById(Long id); Page<DoctorSchedule> search(Long doctorId, Long clinicId, Pageable pageable); }

