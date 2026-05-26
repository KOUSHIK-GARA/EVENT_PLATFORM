package com.eventPlatform.payment_service.strategy;

import com.eventPlatform.payment_service.dtos.GatewayResponse;
import com.eventPlatform.payment_service.dtos.PaymentRequest;
import org.springframework.stereotype.Component;

import java.util.UUID;

@Component
public class CardPaymentStrategy implements PaymentStrategy {
    @Override
    public GatewayResponse processPayment(PaymentRequest requestInfo) {
        GatewayResponse gatewayResponse = GatewayResponse.builder()
                .responseCode("200").success(true)
                .gatewayTransactionId(UUID.randomUUID().toString()).build();
        return gatewayResponse;
    }
}
