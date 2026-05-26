package com.eventPlatform.payment_service.dtos;

import com.eventPlatform.payment_service.enums.PaymentMode;
import jakarta.validation.constraints.NotNull;
import lombok.*;

import java.math.BigDecimal;
import java.util.UUID;

@Data
public class PaymentRequest {
    @NotNull
    private UUID bookingId;
    @NotNull
    private BigDecimal amount;
    @NotNull
    private PaymentMode paymentMode;
}
