package com.company.hospital.infrastructure.repositories;

import com.company.hospital.domain.entities.AppointmentReminder;
import com.company.hospital.domain.repositories.AppointmentReminderRepositoryPort;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface JpaAppointmentReminderRepository extends JpaRepository<AppointmentReminder, Long>, AppointmentReminderRepositoryPort {}

