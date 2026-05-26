package com.eventPlatform.payment_service.strategy;

import com.eventPlatform.payment_service.dtos.GatewayResponse;
import com.eventPlatform.payment_service.dtos.PaymentRequest;

public interface PaymentStrategy {
    public GatewayResponse processPayment(PaymentRequest requestInfo);
}
