package com.eventPlatform.payment_service.repositories;

import com.eventPlatform.payment_service.models.Payment;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;
import java.util.UUID;

public interface PaymentRepository extends JpaRepository<Payment,UUID> {
    public Optional<Payment> findByBookingId(UUID bookingId);
}
