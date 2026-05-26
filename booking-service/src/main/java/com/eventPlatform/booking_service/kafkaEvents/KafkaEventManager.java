package com.eventPlatform.booking_service.kafkaEvents;

import com.eventPlatform.booking_service.enums.BookingEvents;
import com.eventPlatform.booking_service.enums.BookingStatus;
import com.eventPlatform.booking_service.models.Booking;
import com.eventPlatform.booking_service.models.BookingOutbox;
import com.eventPlatform.booking_service.repositories.BookingOutboxRepository;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class KafkaEventManager{
    private final ObjectMapper objectMapper;
    private final BookingOutboxRepository outboxRepository;
    private final ModelMapper modelMapper;

    @Transactional
    public void buildBookingConfirmedEvent(Booking booking) throws JsonProcessingException {
        BookingConfirmedEvent payload = this.modelMapper.map(booking,BookingConfirmedEvent.class);
        EventEnvelope eventEnvelope = this.buildEventEnvelope(booking, BookingEvents.BOOKING_CONFIRMED, payload);
        BookingOutbox outboxItem = BookingOutbox.builder()
                .outboxId(eventEnvelope.getEventId())
                .aggregateId(booking.getBookingId().toString())
                .eventType(BookingEvents.BOOKING_CONFIRMED.name())
                .payload(objectMapper.writeValueAsString(eventEnvelope))
                .status("PENDING")
                .build();
        this.outboxRepository.save(outboxItem);
    }

    @Transactional
    public void buildBookingFailedEvent(Booking booking) throws JsonProcessingException {
        BookingFailedEvent payload = this.modelMapper.map(booking,BookingFailedEvent.class);
        EventEnvelope eventEnvelope = this.buildEventEnvelope(booking, BookingEvents.BOOKING_FAILED, payload);
        BookingOutbox outboxItem = BookingOutbox.builder()
                .outboxId(eventEnvelope.getEventId())
                .aggregateId(booking.getBookingId().toString())
                .eventType(BookingEvents.BOOKING_FAILED.name())
                .payload(objectMapper.writeValueAsString(eventEnvelope))
                .status("PENDING")
                .build();
        this.outboxRepository.save(outboxItem);
    }

    @Transactional
    public void buildBookingCancelledEvent(Booking booking) throws JsonProcessingException {
        BookingCancelledEvent payload = this.modelMapper.map(booking,BookingCancelledEvent.class);
        EventEnvelope eventEnvelope = this.buildEventEnvelope(booking, BookingEvents.BOOKING_CANCELLED, payload);
        BookingOutbox outboxItem = BookingOutbox.builder()
                .outboxId(eventEnvelope.getEventId())
                .aggregateId(booking.getBookingId().toString())
                .eventType(BookingEvents.BOOKING_CANCELLED.name())
                .payload(objectMapper.writeValueAsString(eventEnvelope))
                .status("PENDING")
                .build();
        this.outboxRepository.save(outboxItem);
    }

    @Transactional
    public void buildBookingExpiredEvent(Booking booking) throws JsonProcessingException {
        BookingExpiredEvent payload = this.modelMapper.map(booking,BookingExpiredEvent.class);
        EventEnvelope eventEnvelope = this.buildEventEnvelope(booking, BookingEvents.BOOKING_EXPIRED, payload);
        BookingOutbox outboxItem = BookingOutbox.builder()
                .outboxId(eventEnvelope.getEventId())
                .aggregateId(booking.getBookingId().toString())
                .eventType(BookingEvents.BOOKING_EXPIRED.name())
                .payload(objectMapper.writeValueAsString(eventEnvelope))
                .status("PENDING")
                .build();
        this.outboxRepository.save(outboxItem);
    }


    private <T> EventEnvelope<T> buildEventEnvelope(Booking booking, BookingEvents eventType, T payload){
        return EventEnvelope.<T>builder()
                .eventType(eventType.name())
                .payload(payload)
                .eventId(UUID.randomUUID())
                .aggregateId(booking.getBookingId().toString())
                .timeStamp(LocalDateTime.now())
                .build();
    }
}