package com.company.hospital.infrastructure.repositories;

import com.company.hospital.domain.entities.AppointmentStatusHistory;
import com.company.hospital.domain.repositories.AppointmentStatusHistoryRepositoryPort;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface JpaAppointmentStatusHistoryRepository extends JpaRepository<AppointmentStatusHistory, Long>, AppointmentStatusHistoryRepositoryPort {}

