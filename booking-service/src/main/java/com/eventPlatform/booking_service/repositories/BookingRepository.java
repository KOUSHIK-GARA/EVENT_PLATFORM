package com.eventPlatform.booking_service.repositories;

import com.eventPlatform.booking_service.enums.BookingStatus;
import com.eventPlatform.booking_service.models.Booking;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

public interface BookingRepository extends JpaRepository<Booking, UUID> {
    List<Booking> findByUserId(UUID userId);
    List<Booking> findByShowId(UUID showId);
    List<Booking> findBookingStatusAndExpiresAtBefore(BookingStatus status, LocalDateTime time);
}
