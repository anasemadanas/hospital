package com.company.hospital.infrastructure.repositories;

import com.company.hospital.domain.entities.BloodBankEntities.*;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

public final class JpaBloodBankRepositories {
    private JpaBloodBankRepositories() {}

    @Repository public interface BloodDonors extends JpaRepository<BloodDonor, Long> {}
    @Repository public interface BloodRequests extends JpaRepository<BloodRequest, Long> {}
    @Repository public interface BloodCrossMatches extends JpaRepository<BloodCrossMatch, Long> {}
    @Repository public interface BloodTransfusions extends JpaRepository<BloodTransfusion, Long> {}
}
