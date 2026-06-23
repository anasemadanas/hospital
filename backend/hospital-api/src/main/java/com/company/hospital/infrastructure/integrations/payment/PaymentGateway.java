package com.company.hospital.infrastructure.integrations.payment;
import java.math.BigDecimal;
public interface PaymentGateway { String name(); PaymentResult authorize(String reference,BigDecimal amount,String currency); }
