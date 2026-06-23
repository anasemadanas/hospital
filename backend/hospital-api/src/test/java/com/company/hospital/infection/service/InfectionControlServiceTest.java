package com.company.hospital.infection.service;

import com.company.hospital.infection.infrastructure.InMemoryContactTraceRepository;
import com.company.hospital.infection.infrastructure.InMemoryInfectionCaseRepository;
import com.company.hospital.infection.infrastructure.InMemoryIsolationRepository;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class InfectionControlServiceTest {

    @Test
    void addAndListCases() {
        var caseRepo = new InMemoryInfectionCaseRepository();
        var isoRepo = new InMemoryIsolationRepository();
        var contactRepo = new InMemoryContactTraceRepository();

        var svc = new InfectionControlService(caseRepo, isoRepo, contactRepo);

        var c = svc.addCase("patient-1", "COVID-19", "mild");
        assertNotNull(c.id());
        var all = svc.listCases();
        assertEquals(1, all.size());
        assertEquals("patient-1", all.get(0).patientId());
    }
}
