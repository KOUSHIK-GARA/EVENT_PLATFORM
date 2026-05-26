package com.eventPlatform.payment_service.models;

import com.eventPlatform.payment_service.enums.PaymentStatus;
import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.UUID;


@Entity
@Table(name="payment_attempts")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class PaymentAttempt {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    @Column(name="payment_attempt_id")
    private UUID paymentAttemptId;
    @Column(name="payment_id", nullable = false)
    private UUID paymentId;
    @Column(nullable = false)
    private PaymentStatus status;
    @Column(name = "response_code")
    private String responseCode;
    @Column(name="created_at")
    private LocalDateTime createdAt;

    @PrePersist
    public void onCreate(){
        this.createdAt = LocalDateTime.now();
    }

}
