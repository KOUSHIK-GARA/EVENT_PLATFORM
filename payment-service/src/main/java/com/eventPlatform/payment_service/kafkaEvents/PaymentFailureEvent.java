package com.eventPlatform.payment_service.kafkaEvents;

import com.eventPlatform.payment_service.enums.PaymentMode;
import com.eventPlatform.payment_service.enums.PaymentStatus;
import lombok.*;

import java.math.BigDecimal;
import java.util.UUID;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class PaymentFailureEvent {
    private UUID paymentId;
    private UUID bookingId;
    private BigDecimal amount;
    private PaymentMode paymentMode;
    private PaymentStatus paymentStatus;
}
