package com.eventPlatform.payment_service.models;

import com.eventPlatform.payment_service.enums.PaymentMode;
import com.eventPlatform.payment_service.enums.PaymentStatus;
import jakarta.persistence.*;
import lombok.*;
import org.springframework.cglib.core.Local;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.UUID;

@Entity
@Table(name="payments", uniqueConstraints = {
        @UniqueConstraint(name="uq_payment_per_booking", columnNames = {"booking_id"})
})
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Payment {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    @Column(name="payment_id")
    private UUID paymentId;
    @Column(name="booking_id", nullable = false)
    private UUID bookingId;
    @Column(nullable = false,precision = 12, scale = 2)
    private BigDecimal amount;
    @Column(name="payment_mode",nullable = false)
    @Enumerated(EnumType.STRING)
    private PaymentMode paymentMode;
    @Column(name="payment_status",nullable = false)
    @Enumerated(EnumType.STRING)
    private PaymentStatus paymentStatus;
    @Column(name="transaction_id")
    private String gatewayTransactionId;
    @Column(name="created_at")
    private LocalDateTime createdAt;
    @Column(name="updated_at")
    private LocalDateTime updatedAt;


    @PrePersist
    public void onCreate(){
        this.createdAt = LocalDateTime.now();
        this.updatedAt = LocalDateTime.now();
    }
    @PreUpdate
    public void onUpdate(){
        this.updatedAt = LocalDateTime.now();
    }
}
