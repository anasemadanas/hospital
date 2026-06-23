package com.company.hospital.domain.entities;

import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.Instant;
import java.time.LocalDate;

public final class SafetyOperationsEntities {
	private SafetyOperationsEntities() {}

	@Entity
	@Table(name = "BLOOD_UNIT")
	public static class BloodUnit extends AuditableEntity {
		@Id
		@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "blood_unit_seq")
		@SequenceGenerator(name = "blood_unit_seq", sequenceName = "BLOOD_UNIT_SEQ", allocationSize = 50)
		@Column(name = "BLOOD_UNIT_ID")
		Long id;

		@Column(name = "UNIT_NUMBER", nullable = false, unique = true, length = 80)
		String unitNumber;

		@Column(name = "BLOOD_GROUP", nullable = false, length = 20)
		String bloodGroup;

		@Column(name = "COMPONENT_TYPE", nullable = false, length = 60)
		String componentType;

		@Column(name = "EXPIRY_DATE", nullable = false)
		LocalDate expiryDate;

		@Column(name = "STATUS", nullable = false, length = 30)
		String status = "AVAILABLE";

		@Column(name = "DONOR_ID")
		Long donorId;

		@Column(name = "DONOR_CODE", length = 80)
		String donorCode;

		@Column(name = "COLLECTED_AT")
		LocalDate collectedAt = LocalDate.now();

		@Column(name = "STORAGE_LOCATION", length = 200)
		String storageLocation;

		@Column(name = "COMPATIBILITY_STATUS", nullable = false, length = 30)
		String compatibilityStatus = "PENDING";

		@Column(name = "RESERVED_REQUEST_ID")
		Long reservedRequestId;

		@Column(name = "ISSUED_AT")
		Instant issuedAt;

		protected BloodUnit() {}

		public BloodUnit(String unitNumber, String bloodGroup, String componentType, LocalDate expiryDate) {
			this.unitNumber = unitNumber;
			this.bloodGroup = bloodGroup;
			this.componentType = componentType;
			this.expiryDate = expiryDate;
		}

		public void update(String unitNumber, String bloodGroup, String componentType, Long donorId, String donorCode, LocalDate collectedAt, LocalDate expiryDate, String storageLocation, String status) {
			this.unitNumber = unitNumber;
			this.bloodGroup = bloodGroup;
			this.componentType = componentType;
			this.donorId = donorId;
			this.donorCode = donorCode;
			if (collectedAt != null) {
				this.collectedAt = collectedAt;
			}
			this.expiryDate = expiryDate;
			this.storageLocation = storageLocation;
			if (status != null && !status.isBlank()) {
				this.status = status;
			}
		}

		public void reserve(Long requestId) {
			this.reservedRequestId = requestId;
			this.status = "RESERVED";
			this.compatibilityStatus = "COMPATIBLE";
		}

		public void issue() {
			this.status = "ISSUED";
			this.issuedAt = Instant.now();
		}

		public void transfuse() {
			this.status = "TRANSFUSED";
		}

		public void expire() {
			this.status = "EXPIRED";
		}

		public Long getId() { return id; }
		public String getUnitNumber() { return unitNumber; }
		public String getBloodGroup() { return bloodGroup; }
		public String getComponentType() { return componentType; }
		public LocalDate getExpiryDate() { return expiryDate; }
		public String getStatus() { return status; }
		public Long getDonorId() { return donorId; }
		public String getDonorCode() { return donorCode; }
		public LocalDate getCollectedAt() { return collectedAt; }
		public String getStorageLocation() { return storageLocation; }
		public String getCompatibilityStatus() { return compatibilityStatus; }
		public Long getReservedRequestId() { return reservedRequestId; }
		public Instant getIssuedAt() { return issuedAt; }
	}

	@Entity
	@Table(name = "INFECTION_CASE")
	public static class InfectionCase extends AuditableEntity {
		@Id
		@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "infection_case_seq")
		@SequenceGenerator(name = "infection_case_seq", sequenceName = "INFECTION_CASE_SEQ", allocationSize = 50)
		@Column(name = "INFECTION_CASE_ID")
		Long id;
		String infectionType;
		String status = "OPEN";
		Instant reportedAt = Instant.now();
		boolean isolationRequired;
		String notes;
		protected InfectionCase(){}
		public InfectionCase(String t,boolean i,String n){infectionType=t;isolationRequired=i;notes=n;}
		public Long getId(){return id;}
	}

	@Entity
	@Table(name = "WASTE_MANIFEST")
	public static class WasteManifest extends AuditableEntity {
		@Id
		@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "waste_manifest_seq")
		@SequenceGenerator(name = "waste_manifest_seq", sequenceName = "WASTE_MANIFEST_SEQ", allocationSize = 50)
		@Column(name = "WASTE_MANIFEST_ID")
		Long id;
		String wasteType;
		BigDecimal quantity;
		String unitOfMeasure;
		String status = "PENDING";
		String storageLocation;
		protected WasteManifest(){}
		public WasteManifest(String t,BigDecimal q,String u,String l){wasteType=t;quantity=q;unitOfMeasure=u;storageLocation=l;}
		public Long getId(){return id;}
	}

	@Entity
	@Table(name = "ASSET")
	public static class Asset extends AuditableEntity {
		@Id
		@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "asset_seq")
		@SequenceGenerator(name = "asset_seq", sequenceName = "ASSET_SEQ", allocationSize = 50)
		@Column(name = "ASSET_ID")
		Long id;
		String assetCode;
		String assetName;
		String rfidTagValue;
		String status = "AVAILABLE";
		String location;
		protected Asset(){}
		public Asset(String c,String n,String r,String l){assetCode=c;assetName=n;rfidTagValue=r;location=l;}
		public Long getId(){return id;}
	}
}
