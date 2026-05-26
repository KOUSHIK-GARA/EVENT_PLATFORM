package com.eventPlatform.payment_service.kafkaEvents;

import com.eventPlatform.payment_service.enums.PaymentMode;
import com.eventPlatform.payment_service.enums.PaymentStatus;
import jakarta.persistence.Column;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import lombok.*;

import java.math.BigDecimal;
import java.util.UUID;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class PaymentSuccessEvent {
    private UUID paymentId;
    private UUID bookingId;
    private BigDecimal amount;
    private PaymentMode paymentMode;
    private PaymentStatus paymentStatus;
    private String gatewayTransactionId;
}
