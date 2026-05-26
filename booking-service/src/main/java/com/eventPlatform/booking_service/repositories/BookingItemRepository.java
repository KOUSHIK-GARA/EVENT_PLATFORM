package com.eventPlatform.booking_service.repositories;

import com.eventPlatform.booking_service.models.BookingItem;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.UUID;

public interface BookingItemRepository extends JpaRepository<BookingItem, UUID> {
    public void deleteByBookingId(UUID bookingId);
    public List<BookingItem> findByBookingId(UUID bookingId);
}
