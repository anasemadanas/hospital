package com.company.hospital.infrastructure.integrations.payment;
import java.math.BigDecimal; import org.springframework.stereotype.Component;
@Component public class LocalPaymentGateway implements PaymentGateway {public String name(){return "local";}public PaymentResult authorize(String ref,BigDecimal amount,String currency){return new PaymentResult(false,null,"NOT_CONFIGURED","No external payment gateway is configured.");}}
