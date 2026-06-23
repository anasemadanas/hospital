package com.company.hospital.application.services;

import com.company.hospital.api.responses.PageResponse;
import com.company.hospital.application.dto.BloodBankDtos.*;
import com.company.hospital.domain.entities.BloodBankEntities.*;
import com.company.hospital.domain.enums.BloodType;
import com.company.hospital.domain.exceptions.BusinessException;
import com.company.hospital.domain.exceptions.ResourceNotFoundException;
import com.company.hospital.infrastructure.audit.AuditEventPublisher;
import com.company.hospital.infrastructure.repositories.JpaBloodBankRepositories.*;
import com.company.hospital.infrastructure.repositories.JpaSafetyOperationsRepositories.BloodUnits;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.StringUtils;

import java.time.LocalDate;
import java.util.Locale;

@Service
public class DefaultBloodBankService {
    private final BloodDonors donors;
    private final BloodUnits units;
    private final BloodRequests requests;
    private final BloodCrossMatches crossMatches;
    private final BloodTransfusions transfusions;
    private final AuditEventPublisher audit;

    public DefaultBloodBankService(BloodDonors donors, BloodUnits units, BloodRequests requests, BloodCrossMatches crossMatches, BloodTransfusions transfusions, AuditEventPublisher audit) {
        this.donors = donors;
        this.units = units;
        this.requests = requests;
        this.crossMatches = crossMatches;
        this.transfusions = transfusions;
        this.audit = audit;
    }

    @Transactional
    public DonorResponse registerDonor(DonorRequest request) {
        BloodDonor donor = donors.save(new BloodDonor(request.donorCode(), request.fullName(), normalizeGroup(request.bloodGroup()), request.phoneNumber(), request.emailAddress(), request.lastDonationDate(), normalizeText(request.eligibilityStatus(), "ELIGIBLE"), request.notes()));
        audit.publish("BLOOD_BANK", "CREATE_DONOR", "BloodDonor", String.valueOf(donor.getId()));
        return donorResponse(donor);
    }

    @Transactional
    public DonorResponse updateDonor(Long id, DonorRequest request) {
        BloodDonor donor = donor(id);
        donor.update(request.donorCode(), request.fullName(), normalizeGroup(request.bloodGroup()), request.phoneNumber(), request.emailAddress(), request.lastDonationDate(), request.eligibilityStatus(), request.notes());
        donor = donors.save(donor);
        audit.publish("BLOOD_BANK", "UPDATE_DONOR", "BloodDonor", String.valueOf(donor.getId()));
        return donorResponse(donor);
    }

    @Transactional(readOnly = true)
    public DonorResponse getDonor(Long id) {
        return donorResponse(donor(id));
    }

    @Transactional(readOnly = true)
    public PageResponse<DonorResponse> searchDonors(String search, Pageable pageable) {
        return page(filter(donors.findAll(pageable), donor -> matches(donor.getDonorCode(), search) || matches(donor.getFullName(), search) || matches(donor.getBloodGroup(), search)), this::donorResponse);
    }

    @Transactional
    public UnitResponse registerUnit(UnitRequest request) {
        BloodUnit unit = units.save(new BloodUnit(request.unitNumber(), normalizeGroup(request.bloodGroup()), request.componentType(), request.donorId(), request.donorCode(), request.collectedAt(), request.expiryDate(), request.storageLocation(), normalizeText(request.status(), "AVAILABLE")));
        audit.publish("BLOOD_BANK", "CREATE_UNIT", "BloodUnit", String.valueOf(unit.getId()));
        return unitResponse(unit);
    }

    @Transactional
    public UnitResponse updateUnit(Long id, UnitRequest request) {
        BloodUnit unit = unit(id);
        unit.update(request.unitNumber(), normalizeGroup(request.bloodGroup()), request.componentType(), request.donorId(), request.donorCode(), request.collectedAt(), request.expiryDate(), request.storageLocation(), request.status());
        unit = units.save(unit);
        audit.publish("BLOOD_BANK", "UPDATE_UNIT", "BloodUnit", String.valueOf(unit.getId()));
        return unitResponse(unit);
    }

    @Transactional(readOnly = true)
    public UnitResponse getUnit(Long id) {
        return unitResponse(unit(id));
    }

    @Transactional(readOnly = true)
    public PageResponse<UnitResponse> searchUnits(String search, String status, Pageable pageable) {
        return page(filter(units.findAll(pageable), unit -> matches(unit.getUnitNumber(), search) || matches(unit.getBloodGroup(), search) || matches(unit.getComponentType(), search) || matches(unit.getStatus(), status)), this::unitResponse);
    }

    @Transactional(readOnly = true)
    public PageResponse<UnitResponse> monitorExpiry(Integer days, Pageable pageable) {
        int window = days == null || days < 1 ? 30 : days;
        LocalDate cutoff = LocalDate.now().plusDays(window);
        return page(filter(units.findAll(pageable), unit -> unit.getExpiryDate() != null && !unit.getExpiryDate().isAfter(cutoff)), this::unitResponse);
    }

    @Transactional
    public RequestResponse createRequest(RequestRequest request) {
        BloodRequest bloodRequest = new BloodRequest(request.patientId(), request.requestedBy(), normalizeGroup(request.requestedBloodGroup()), request.componentType(), request.unitsRequested(), normalizeText(request.priority(), "NORMAL"), request.neededBy(), request.notes());
        bloodRequest.setRequestNumber(nextNumber("BR", requests.count()));
        bloodRequest = requests.save(bloodRequest);
        audit.publish("BLOOD_BANK", "CREATE_REQUEST", "BloodRequest", String.valueOf(bloodRequest.getId()));
        return requestResponse(bloodRequest);
    }

    @Transactional
    public RequestResponse updateRequest(Long id, RequestRequest request) {
        BloodRequest bloodRequest = requestEntity(id);
        bloodRequest.update(request.patientId(), request.requestedBy(), normalizeGroup(request.requestedBloodGroup()), request.componentType(), request.unitsRequested(), request.priority(), request.neededBy(), normalizeText(request.status(), bloodRequest.getStatus()), request.notes());
        bloodRequest = requests.save(bloodRequest);
        audit.publish("BLOOD_BANK", "UPDATE_REQUEST", "BloodRequest", String.valueOf(bloodRequest.getId()));
        return requestResponse(bloodRequest);
    }

    @Transactional(readOnly = true)
    public RequestResponse getRequest(Long id) {
        return requestResponse(requestEntity(id));
    }

    @Transactional(readOnly = true)
    public PageResponse<RequestResponse> searchRequests(String search, String status, Pageable pageable) {
        return page(filter(requests.findAll(pageable), request -> matches(request.getRequestNumber(), search) || matches(request.getRequestedBy(), search) || matches(request.getRequestedBloodGroup(), search) || matches(request.getStatus(), status)), this::requestResponse);
    }

    @Transactional
    public CompatibilityResponse checkCompatibility(Long requestId, CrossMatchRequest request) {
        BloodRequest bloodRequest = requestEntity(requestId);
        BloodUnit bloodUnit = unit(request.unitId());
        boolean compatible = compatible(bloodUnit.getBloodGroup(), bloodRequest.getRequestedBloodGroup());
        if (compatible) {
            bloodRequest.markCompatible();
            bloodUnit.update(bloodUnit.getUnitNumber(), bloodUnit.getBloodGroup(), bloodUnit.getComponentType(), bloodUnit.getDonorId(), bloodUnit.getDonorCode(), bloodUnit.getCollectedAt(), bloodUnit.getExpiryDate(), bloodUnit.getStorageLocation(), bloodUnit.getStatus());
            requests.save(bloodRequest);
            units.save(bloodUnit);
        } else {
            bloodRequest.markRejected();
            requests.save(bloodRequest);
        }
        audit.publish("BLOOD_BANK", "CHECK_COMPATIBILITY", "BloodRequest", String.valueOf(bloodRequest.getId()));
        return new CompatibilityResponse(bloodRequest.getId(), bloodUnit.getId(), bloodRequest.getRequestedBloodGroup(), bloodUnit.getBloodGroup(), compatible, compatible ? "Compatible" : "Incompatible blood group.");
    }

    @Transactional
    public CrossMatchResponse crossMatch(Long requestId, CrossMatchRequest request) {
        CompatibilityResponse compatibility = checkCompatibility(requestId, request);
        if (!compatibility.compatible()) {
            throw new BusinessException("BLOOD_INCOMPATIBLE", compatibility.reason());
        }
        BloodRequest bloodRequest = requestEntity(requestId);
        BloodUnit bloodUnit = unit(request.unitId());
        bloodRequest.markCrossMatched();
        bloodUnit.reserve(bloodRequest.getId());
        BloodCrossMatch crossMatch = crossMatches.save(new BloodCrossMatch(bloodRequest.getId(), bloodUnit.getId(), normalizeText(request.method(), "IMMEDIATE_SPIN"), "COMPATIBLE", "COMPATIBLE", request.notes()));
        requests.save(bloodRequest);
        units.save(bloodUnit);
        audit.publish("BLOOD_BANK", "CROSS_MATCH", "BloodCrossMatch", String.valueOf(crossMatch.getId()));
        return crossMatchResponse(crossMatch);
    }

    @Transactional
    public TransfusionResponse issueTransfusion(Long requestId, TransfusionRequest request) {
        BloodRequest bloodRequest = requestEntity(requestId);
        BloodUnit bloodUnit = unit(request.unitId());
        BloodCrossMatch crossMatch = crossMatches.findAll().stream().filter(entry -> entry.getRequestId().equals(requestId) && entry.getUnitId().equals(request.unitId()) && "COMPATIBLE".equalsIgnoreCase(entry.getResult())).reduce((first, second) -> second).orElseThrow(() -> new BusinessException("CROSSMATCH_REQUIRED", "Cross match must be completed before transfusion."));
        if (!"COMPATIBLE".equalsIgnoreCase(crossMatch.getResult())) {
            throw new BusinessException("BLOOD_INCOMPATIBLE", "Blood unit is not compatible for transfusion.");
        }
        bloodRequest.markIssued();
        bloodUnit.issue();
        BloodTransfusion transfusion = transfusions.save(new BloodTransfusion(nextNumber("TXF", transfusions.count()), bloodRequest.getId(), bloodUnit.getId(), bloodRequest.getPatientId(), request.performer(), request.notes()));
        requests.save(bloodRequest);
        units.save(bloodUnit);
        audit.publish("BLOOD_BANK", "ISSUE_TRANSFUSION", "BloodTransfusion", String.valueOf(transfusion.getId()));
        return transfusionResponse(transfusion);
    }

    @Transactional
    public TransfusionResponse completeTransfusion(Long id, String notes) {
        BloodTransfusion transfusion = transfusion(id);
        transfusion.complete();
        transfusions.save(transfusion);
        BloodRequest request = requestEntity(transfusion.getRequestId());
        request.markCompleted();
        requests.save(request);
        BloodUnit unit = unit(transfusion.getUnitId());
        unit.transfuse();
        units.save(unit);
        audit.publish("BLOOD_BANK", "COMPLETE_TRANSFUSION", "BloodTransfusion", String.valueOf(transfusion.getId()));
        return transfusionResponse(transfusion);
    }

    @Transactional
    public TransfusionResponse cancelTransfusion(Long id, String notes) {
        BloodTransfusion transfusion = transfusion(id);
        transfusion.cancel(notes);
        transfusions.save(transfusion);
        audit.publish("BLOOD_BANK", "CANCEL_TRANSFUSION", "BloodTransfusion", String.valueOf(transfusion.getId()));
        return transfusionResponse(transfusion);
    }

    @Transactional(readOnly = true)
    public TransfusionResponse getTransfusion(Long id) {
        return transfusionResponse(transfusion(id));
    }

    @Transactional(readOnly = true)
    public PageResponse<TransfusionResponse> searchTransfusions(String search, String status, Pageable pageable) {
        return page(filter(transfusions.findAll(pageable), transfusion -> matches(transfusion.getTransfusionNumber(), search) || matches(transfusion.getStatus(), status) || matches(String.valueOf(transfusion.getPatientId()), search)), this::transfusionResponse);
    }

    private boolean compatible(String donorBloodGroup, String requestedBloodGroup) {
        BloodType donor = bloodType(donorBloodGroup);
        BloodType recipient = bloodType(requestedBloodGroup);
        return switch (donor) {
            case O_NEGATIVE -> true;
            case O_POSITIVE -> recipient == BloodType.O_POSITIVE || recipient == BloodType.A_POSITIVE || recipient == BloodType.B_POSITIVE || recipient == BloodType.AB_POSITIVE;
            case A_NEGATIVE -> recipient == BloodType.A_NEGATIVE || recipient == BloodType.A_POSITIVE || recipient == BloodType.AB_NEGATIVE || recipient == BloodType.AB_POSITIVE;
            case A_POSITIVE -> recipient == BloodType.A_POSITIVE || recipient == BloodType.AB_POSITIVE;
            case B_NEGATIVE -> recipient == BloodType.B_NEGATIVE || recipient == BloodType.B_POSITIVE || recipient == BloodType.AB_NEGATIVE || recipient == BloodType.AB_POSITIVE;
            case B_POSITIVE -> recipient == BloodType.B_POSITIVE || recipient == BloodType.AB_POSITIVE;
            case AB_NEGATIVE -> recipient == BloodType.AB_NEGATIVE || recipient == BloodType.AB_POSITIVE;
            case AB_POSITIVE -> recipient == BloodType.AB_POSITIVE;
            case UNKNOWN -> false;
        };
    }

    private BloodType bloodType(String value) {
        if (!StringUtils.hasText(value)) {
            throw new BusinessException("INVALID_BLOOD_TYPE", "Blood type is required.");
        }
        String normalized = value.trim().toUpperCase(Locale.ROOT).replace(' ', '_');
        normalized = normalized.replace("O+", "O_POSITIVE").replace("O-", "O_NEGATIVE");
        normalized = normalized.replace("A+", "A_POSITIVE").replace("A-", "A_NEGATIVE");
        normalized = normalized.replace("B+", "B_POSITIVE").replace("B-", "B_NEGATIVE");
        normalized = normalized.replace("AB+", "AB_POSITIVE").replace("AB-", "AB_NEGATIVE");
        normalized = normalized.replace("POSITIVE", "POSITIVE").replace("NEGATIVE", "NEGATIVE");
        try {
            return BloodType.valueOf(normalized);
        } catch (IllegalArgumentException ex) {
            throw new BusinessException("INVALID_BLOOD_TYPE", "Unsupported blood type: " + value);
        }
    }

    private BloodDonor donor(Long id) {
        return donors.findById(id).orElseThrow(() -> new ResourceNotFoundException("Blood donor was not found."));
    }

    private BloodUnit unit(Long id) {
        return units.findById(id).orElseThrow(() -> new ResourceNotFoundException("Blood unit was not found."));
    }

    private BloodRequest requestEntity(Long id) {
        return requests.findById(id).orElseThrow(() -> new ResourceNotFoundException("Blood request was not found."));
    }

    private BloodTransfusion transfusion(Long id) {
        return transfusions.findById(id).orElseThrow(() -> new ResourceNotFoundException("Blood transfusion was not found."));
    }

    private DonorResponse donorResponse(BloodDonor donor) {
        return new DonorResponse(donor.getId(), donor.getDonorCode(), donor.getFullName(), donor.getBloodGroup(), donor.getPhoneNumber(), donor.getEmailAddress(), donor.getLastDonationDate(), donor.getEligibilityStatus(), donor.getNotes());
    }

    private UnitResponse unitResponse(BloodUnit unit) {
        return new UnitResponse(unit.getId(), unit.getUnitNumber(), unit.getDonorId(), unit.getDonorCode(), unit.getBloodGroup(), unit.getComponentType(), unit.getCollectedAt(), unit.getExpiryDate(), unit.getStorageLocation(), unit.getStatus(), unit.getCompatibilityStatus(), unit.getExpiryDate() != null && unit.getExpiryDate().isBefore(LocalDate.now()));
    }

    private RequestResponse requestResponse(BloodRequest request) {
        return new RequestResponse(request.getId(), request.getRequestNumber(), request.getPatientId(), request.getRequestedBy(), request.getRequestedBloodGroup(), request.getComponentType(), request.getUnitsRequested(), request.getUnitsFulfilled(), request.getPriority(), request.getStatus(), request.getRequestedAt(), request.getNeededBy(), request.getCompatibilityStatus(), request.getNotes());
    }

    private CrossMatchResponse crossMatchResponse(BloodCrossMatch crossMatch) {
        return new CrossMatchResponse(crossMatch.getId(), crossMatch.getRequestId(), crossMatch.getUnitId(), crossMatch.getMethod(), crossMatch.getResult(), crossMatch.getStatus(), crossMatch.getPerformedAt(), crossMatch.getNotes());
    }

    private TransfusionResponse transfusionResponse(BloodTransfusion transfusion) {
        return new TransfusionResponse(transfusion.getId(), transfusion.getTransfusionNumber(), transfusion.getRequestId(), transfusion.getUnitId(), transfusion.getPatientId(), transfusion.getStatus(), transfusion.getCompatibilityStatus(), transfusion.getCrossmatchStatus(), transfusion.getScheduledAt(), transfusion.getStartedAt(), transfusion.getCompletedAt(), transfusion.getPerformer(), transfusion.getNotes());
    }

    private String normalizeGroup(String group) {
        if (!StringUtils.hasText(group)) {
            return "UNKNOWN";
        }
        String normalized = group.trim().toUpperCase(Locale.ROOT).replace(' ', '_');
        normalized = normalized.replace("O+", "O_POSITIVE").replace("O-", "O_NEGATIVE");
        normalized = normalized.replace("A+", "A_POSITIVE").replace("A-", "A_NEGATIVE");
        normalized = normalized.replace("B+", "B_POSITIVE").replace("B-", "B_NEGATIVE");
        normalized = normalized.replace("AB+", "AB_POSITIVE").replace("AB-", "AB_NEGATIVE");
        return normalized;
    }

    private String normalizeText(String value, String fallback) {
        return StringUtils.hasText(value) ? value.trim() : fallback;
    }

    private String nextNumber(String prefix, long count) {
        return prefix + "-" + String.format("%08d", count + 1);
    }

    private boolean matches(String value, String search) {
        return !StringUtils.hasText(search) || (value != null && value.toLowerCase(Locale.ROOT).contains(search.trim().toLowerCase(Locale.ROOT)));
    }

    private <T> Page<T> filter(Page<T> page, java.util.function.Predicate<T> predicate) {
        return new org.springframework.data.domain.PageImpl<>(page.getContent().stream().filter(predicate).toList(), page.getPageable(), page.getTotalElements());
    }

    private <T, R> PageResponse<R> page(Page<T> page, java.util.function.Function<T, R> mapper) {
        return new PageResponse<>(page.getContent().stream().map(mapper).toList(), page.getNumber(), page.getSize(), page.getTotalElements(), page.getTotalPages());
    }
}
