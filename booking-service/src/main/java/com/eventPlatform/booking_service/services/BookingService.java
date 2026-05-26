package com.eventPlatform.booking_service.services;

import com.eventPlatform.booking_service.DTOs.booking.BookingDTO;
import com.eventPlatform.booking_service.DTOs.booking.BookingRequest;
import com.eventPlatform.booking_service.kafkaEvents.EventEnvelope;
import com.eventPlatform.booking_service.models.Booking;

import java.util.List;
import java.util.UUID;

public interface BookingService {
    public BookingDTO createBooking(BookingRequest bookingInfo);
    public BookingDTO updateBooking(BookingDTO bookingInfo);
    public BookingDTO getBookingById(UUID bookingId);
    public List<BookingDTO> getAllBookings(UUID userId, UUID ShowId);
    public Boolean cancelBooking(UUID bookingId);
    public void expireBookings();
    public void confirmBooking(EventEnvelope eventEnvelope);
    public void rollbackBooking(EventEnvelope eventEnvelope);
}
