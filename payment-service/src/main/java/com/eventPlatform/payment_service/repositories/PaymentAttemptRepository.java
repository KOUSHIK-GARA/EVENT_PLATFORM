package com.eventPlatform.payment_service.repositories;

import com.eventPlatform.payment_service.models.Payment;
import com.eventPlatform.payment_service.models.PaymentAttempt;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;
import java.util.UUID;

public interface PaymentAttemptRepository extends JpaRepository<PaymentAttempt, UUID> {
}
