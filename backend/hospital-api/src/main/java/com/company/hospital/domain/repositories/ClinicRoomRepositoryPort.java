package com.company.hospital.domain.repositories;

import com.company.hospital.domain.entities.ClinicRoom;
import com.company.hospital.domain.enums.ClinicRoomStatus;
import org.springframework.data.domain.*;
import java.util.Optional;

public interface ClinicRoomRepositoryPort { ClinicRoom save(ClinicRoom room); Optional<ClinicRoom> findActiveById(Long id); Page<ClinicRoom> search(String search, ClinicRoomStatus status, Pageable pageable); boolean existsDuplicateRoomCode(Long clinicId, String roomCode, Long excludedId); }

