package com.company.hospital.shared.utils;

import java.util.UUID;

public final class CorrelationId {

    private CorrelationId() {
    }

    public static String newId() {
        return UUID.randomUUID().toString();
    }
}

