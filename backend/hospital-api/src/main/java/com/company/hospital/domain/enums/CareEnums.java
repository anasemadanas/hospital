package com.company.hospital.domain.enums;

public final class CareEnums {
    private CareEnums() {}
    public enum EmergencyStatus { REGISTERED, TRIAGED, ADMITTED, DISCHARGED, CANCELLED }
    public enum EmergencyPriority { RESUSCITATION, EMERGENT, URGENT, LESS_URGENT, NON_URGENT }
    public enum AdmissionStatus { ADMITTED, TRANSFERRED, DISCHARGED, CANCELLED }
    public enum BedStatus { AVAILABLE, OCCUPIED, MAINTENANCE, RESERVED }
    public enum SurgeryStatus { SCHEDULED, IN_PROGRESS, COMPLETED, CANCELLED }
    public enum MaternityStatus { ACTIVE, DELIVERED, DISCHARGED, CANCELLED }
    public enum DeliveryType { NORMAL, C_SECTION, ASSISTED }
    public enum EndoscopyStatus { SCHEDULED, COMPLETED, CANCELLED }
}

