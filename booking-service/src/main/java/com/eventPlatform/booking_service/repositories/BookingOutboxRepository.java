package com.eventPlatform.booking_service.repositories;

import com.eventPlatform.booking_service.models.BookingOutbox;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.UUID;

public interface BookingOutboxRepository extends JpaRepository<BookingOutbox, UUID> {
    List<BookingOutbox>findTop50ByStatusOrderByCreatedAtAsc(String status);
}
