package com.company.hospital.application.services;

import com.company.hospital.api.responses.PageResponse;
import com.company.hospital.application.dto.*;
import com.company.hospital.domain.entities.*;
import com.company.hospital.domain.enums.*;
import com.company.hospital.domain.exceptions.*;
import com.company.hospital.domain.repositories.*;
import com.company.hospital.infrastructure.audit.AuditEventPublisher;
import org.springframework.data.domain.*;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.StringUtils;

@Service
public class DefaultClinicRoomService implements ClinicRoomService {
    private final ClinicRoomRepositoryPort rooms; private final ClinicRepositoryPort clinics; private final CurrentUserService current; private final AuditEventPublisher audit;
    public DefaultClinicRoomService(ClinicRoomRepositoryPort rooms, ClinicRepositoryPort clinics, CurrentUserService current, AuditEventPublisher audit){this.rooms=rooms;this.clinics=clinics;this.current=current;this.audit=audit;}
    @Transactional public ClinicRoomResponse create(ClinicRoomRequest r){ Clinic c=clinic(r.clinicId()); if(rooms.existsDuplicateRoomCode(r.clinicId(),r.roomCode(),null)) throw new BusinessException("DUPLICATE_CLINIC_ROOM","Clinic room code already exists in this clinic."); ClinicRoom room=rooms.save(new ClinicRoom(c,r.roomCode(),r.roomName(),r.location(),r.status()==null?ClinicRoomStatus.ACTIVE:r.status())); audit.publish("CLINIC_ROOM","CREATE_ROOM","ClinicRoom",String.valueOf(room.getId())); return map(room);}
    @Transactional public ClinicRoomResponse update(Long id, ClinicRoomRequest r){ ClinicRoom room=load(id); Clinic c=clinic(r.clinicId()); if(rooms.existsDuplicateRoomCode(r.clinicId(),r.roomCode(),id)) throw new BusinessException("DUPLICATE_CLINIC_ROOM","Clinic room code already exists in this clinic."); room.update(c,r.roomCode(),r.roomName(),r.location(),r.status()==null?room.getStatus():r.status()); audit.publish("CLINIC_ROOM","UPDATE_ROOM","ClinicRoom",String.valueOf(id)); return map(rooms.save(room));}
    @Transactional(readOnly=true) public ClinicRoomResponse get(Long id){ return map(load(id));}
    @Transactional(readOnly=true) public PageResponse<ClinicRoomResponse> search(String q, ClinicRoomStatus s, Pageable p){ Page<ClinicRoom> page=rooms.search(StringUtils.hasText(q)?q.trim():null,s,p); return new PageResponse<>(page.getContent().stream().map(this::map).toList(),page.getNumber(),page.getSize(),page.getTotalElements(),page.getTotalPages());}
    @Transactional public void delete(Long id){ ClinicRoom r=load(id); r.markDeleted(current.getCurrentUsername()); rooms.save(r);}
    private ClinicRoom load(Long id){ return rooms.findActiveById(id).orElseThrow(()->new ResourceNotFoundException("Clinic room was not found."));}
    private Clinic clinic(Long id){ return clinics.findActiveById(id).orElseThrow(()->new ResourceNotFoundException("Clinic was not found."));}
    private ClinicRoomResponse map(ClinicRoom r){ return new ClinicRoomResponse(r.getId(),r.getClinic().getId(),r.getClinic().getClinicName(),r.getRoomCode(),r.getRoomName(),r.getLocation(),r.getStatus());}
}

