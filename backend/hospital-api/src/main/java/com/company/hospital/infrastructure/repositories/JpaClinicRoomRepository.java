package com.company.hospital.infrastructure.repositories;

import com.company.hospital.domain.entities.ClinicRoom;
import com.company.hospital.domain.enums.ClinicRoomStatus;
import com.company.hospital.domain.repositories.ClinicRoomRepositoryPort;
import org.springframework.data.domain.*;
import org.springframework.data.jpa.repository.*;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import java.util.Optional;

@Repository
public interface JpaClinicRoomRepository extends JpaRepository<ClinicRoom, Long>, ClinicRoomRepositoryPort {
    @Query("select r from ClinicRoom r where r.id=:id and r.deleted=false")
    Optional<ClinicRoom> findActiveById(@Param("id") Long id);
    @Query("select r from ClinicRoom r where r.deleted=false and (:status is null or r.status=:status) and (:search is null or lower(r.roomCode) like lower(concat(concat('%',:search),'%')) or lower(r.roomName) like lower(concat(concat('%',:search),'%')))")
    Page<ClinicRoom> search(@Param("search") String search, @Param("status") ClinicRoomStatus status, Pageable pageable);
    @Query("select count(r)>0 from ClinicRoom r where r.deleted=false and r.clinic.id=:clinicId and lower(r.roomCode)=lower(:roomCode) and (:excludedId is null or r.id<>:excludedId)")
    boolean existsDuplicateRoomCode(@Param("clinicId") Long clinicId, @Param("roomCode") String roomCode, @Param("excludedId") Long excludedId);
}

