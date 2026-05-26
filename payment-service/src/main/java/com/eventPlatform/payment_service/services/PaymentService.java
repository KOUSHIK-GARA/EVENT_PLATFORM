package com.eventPlatform.payment_service.services;

import com.eventPlatform.payment_service.dtos.PaymentRequest;
import com.eventPlatform.payment_service.dtos.PaymentResponse;
import com.eventPlatform.payment_service.kafkaEvents.EventEnvelope;

public interface PaymentService {
    public PaymentResponse payAmount(PaymentRequest requestInfo);
    public void initiateRefund(EventEnvelope envelope);
    public void rejectPaymentRequest(EventEnvelope envelope);
}
