package com.eventPlatform.payment_service.exceptions;

import com.eventPlatform.payment_service.dtos.PaymentResponse;
import lombok.Getter;

@Getter
public class PaymentFailureException extends RuntimeException {
    private PaymentResponse paymentResponse;
    public PaymentFailureException(String message, PaymentResponse response){
        super(message);
        this.paymentResponse = response;
    }
}
