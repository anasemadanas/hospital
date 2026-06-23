package com.company.hospital.application.services;

import com.company.hospital.application.dto.BloodBankDtos.*;
import com.company.hospital.domain.entities.BloodBankEntities.*;
import com.company.hospital.infrastructure.audit.AuditEventPublisher;
import com.company.hospital.infrastructure.repositories.JpaBloodBankRepositories.*;
import com.company.hospital.infrastructure.repositories.JpaSafetyOperationsRepositories.BloodUnits;
import org.junit.jupiter.api.Test;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.PageRequest;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

class DefaultBloodBankServiceTest {
    @Test
    void workflowCompletesForCompatibleBlood() {
        BloodDonors donors = mock(BloodDonors.class);
        BloodUnits units = mock(BloodUnits.class);
        BloodRequests requests = mock(BloodRequests.class);
        BloodCrossMatches crossMatches = mock(BloodCrossMatches.class);
        BloodTransfusions transfusions = mock(BloodTransfusions.class);
        AuditEventPublisher audit = mock(AuditEventPublisher.class);
        DefaultBloodBankService service = new DefaultBloodBankService(donors, units, requests, crossMatches, transfusions, audit);

        BloodUnit bloodUnit = new BloodUnit("U-1", "O_NEGATIVE", "PACKED_RED_CELLS", LocalDate.now().plusDays(10));
        when(units.save(any())).thenAnswer(invocation -> invocation.getArgument(0));
        when(units.findById(1L)).thenReturn(Optional.of(bloodUnit));
        when(requests.save(any())).thenAnswer(invocation -> invocation.getArgument(0));
        when(requests.findById(1L)).thenReturn(Optional.of(new BloodRequest(100L, "Dr. Smith", "O_NEGATIVE", "PACKED_RED_CELLS", 1, "NORMAL", LocalDate.now().plusDays(1), null)));
        when(requests.count()).thenReturn(0L);
        when(crossMatches.save(any())).thenAnswer(invocation -> invocation.getArgument(0));
        when(crossMatches.findById(anyLong())).thenReturn(Optional.of(new BloodCrossMatch(1L, 1L, "IMMEDIATE_SPIN", "COMPATIBLE", "COMPATIBLE", null)));
        when(crossMatches.findAll()).thenReturn(List.of(new BloodCrossMatch(1L, 1L, "IMMEDIATE_SPIN", "COMPATIBLE", "COMPATIBLE", null)));
        when(transfusions.save(any())).thenAnswer(invocation -> invocation.getArgument(0));
        when(transfusions.count()).thenReturn(0L);
        when(transfusions.findById(1L)).thenReturn(Optional.of(new BloodTransfusion("TXF-1", 1L, 1L, 100L, "Nurse", null)));
        when(donors.save(any())).thenAnswer(invocation -> invocation.getArgument(0));

        var donor = service.registerDonor(new DonorRequest("D-1", "Jane Donor", "O-", null, null, LocalDate.now().minusYears(1), null, null));
        var unit = service.registerUnit(new UnitRequest("U-1", "O-", "PACKED_RED_CELLS", donor.id(), donor.donorCode(), LocalDate.now(), LocalDate.now().plusDays(10), "Fridge A", null));
        var request = service.createRequest(new RequestRequest(100L, "Dr. Smith", "O-", "PACKED_RED_CELLS", 1, "NORMAL", LocalDate.now().plusDays(1), null, null));
        var compatibility = service.checkCompatibility(request.id(), new CrossMatchRequest(unit.id(), "IMMEDIATE_SPIN", null));
        var crossmatch = service.crossMatch(request.id(), new CrossMatchRequest(unit.id(), "IMMEDIATE_SPIN", null));
        var transfusion = service.issueTransfusion(request.id(), new TransfusionRequest(unit.id(), "Nurse", null));
        var completed = service.completeTransfusion(transfusion.id(), "done");

        assertThat(compatibility.compatible()).isTrue();
        assertThat(crossmatch.result()).isEqualTo("COMPATIBLE");
        assertThat(transfusion.status()).isEqualTo("PENDING");
        assertThat(completed.status()).isEqualTo("COMPLETED");
        verify(audit, atLeastOnce()).publish(eq("BLOOD_BANK"), anyString(), anyString(), anyString());
    }

    @Test
    void monitorExpiryReturnsNearExpiryUnits() {
        BloodDonors donors = mock(BloodDonors.class);
        BloodUnits units = mock(BloodUnits.class);
        BloodRequests requests = mock(BloodRequests.class);
        BloodCrossMatches crossMatches = mock(BloodCrossMatches.class);
        BloodTransfusions transfusions = mock(BloodTransfusions.class);
        AuditEventPublisher audit = mock(AuditEventPublisher.class);
        DefaultBloodBankService service = new DefaultBloodBankService(donors, units, requests, crossMatches, transfusions, audit);

        when(units.findAll(any(PageRequest.class))).thenReturn(new PageImpl<>(List.of(new BloodUnit("U-2", "A_POSITIVE", "PLATELETS", LocalDate.now().plusDays(5)))));

        var page = service.monitorExpiry(10, PageRequest.of(0, 20));
        assertThat(page.items()).hasSize(1);
    }
}
