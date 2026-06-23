package com.company.hospital.api.controllers;

import com.company.hospital.api.responses.*;
import com.company.hospital.application.dto.*;
import com.company.hospital.application.services.ClinicRoomService;
import com.company.hospital.domain.enums.ClinicRoomStatus;
import jakarta.validation.Valid;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

@RestController @RequestMapping("/api/clinic-rooms")
public class ClinicRoomController {
    private final ClinicRoomService service;
    public ClinicRoomController(ClinicRoomService service){this.service=service;}
    @PostMapping @PreAuthorize("@rbac.hasPermission(authentication,'CLINIC_ROOM_CREATE')") public ResponseEntity<ApiResponse<ClinicRoomResponse>> create(@Valid @RequestBody ClinicRoomRequest r){return ResponseEntity.ok(ApiResponse.success(service.create(r)));}
    @PutMapping("/{id}") @PreAuthorize("@rbac.hasPermission(authentication,'CLINIC_ROOM_UPDATE')") public ResponseEntity<ApiResponse<ClinicRoomResponse>> update(@PathVariable Long id,@Valid @RequestBody ClinicRoomRequest r){return ResponseEntity.ok(ApiResponse.success(service.update(id,r)));}
    @GetMapping("/{id}") @PreAuthorize("@rbac.hasPermission(authentication,'CLINIC_ROOM_VIEW')") public ResponseEntity<ApiResponse<ClinicRoomResponse>> get(@PathVariable Long id){return ResponseEntity.ok(ApiResponse.success(service.get(id)));}
    @GetMapping @PreAuthorize("@rbac.hasPermission(authentication,'CLINIC_ROOM_SEARCH')") public ResponseEntity<ApiResponse<PageResponse<ClinicRoomResponse>>> search(@RequestParam(required=false) String search,@RequestParam(required=false) ClinicRoomStatus status,@PageableDefault(size=20,sort="roomName") Pageable p){return ResponseEntity.ok(ApiResponse.success(service.search(search,status,p)));}
    @DeleteMapping("/{id}") @PreAuthorize("@rbac.hasPermission(authentication,'CLINIC_ROOM_DELETE')") public ResponseEntity<ApiResponse<Void>> delete(@PathVariable Long id){service.delete(id); return ResponseEntity.ok(ApiResponse.success("Clinic room deleted successfully.",null));}
}

