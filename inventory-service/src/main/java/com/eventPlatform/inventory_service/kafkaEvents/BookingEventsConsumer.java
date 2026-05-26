package com.eventPlatform.inventory_service.kafkaEvents;

import com.eventPlatform.inventory_service.models.CategoryInventory;
import com.eventPlatform.inventory_service.models.SeatInventory;
import com.eventPlatform.inventory_service.services.CategoryInventoryService;
import com.eventPlatform.inventory_service.services.SeatInventoryService;
import com.fasterxml.jackson.databind.ObjectMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class BookingEventsConsumer {
    private final ObjectMapper objectMapper;
    private SeatInventoryService seatInventoryService;
    private CategoryInventoryService categoryInventoryService;

    @KafkaListener(topics="${spring.topics.booking-events}", groupId = "${spring.kafka.consumer.group-id}")
    public void consumeBookingEvents(String message) throws Exception{
        EventEnvelope envelope = objectMapper.readValue(message, EventEnvelope.class);
        switch(envelope.getEventType()){
            case "BOOKING_CONFIRMED" :
                handleBookingConfirmed(envelope);
                break;
            case "BOOKING_FAILED":
                handleBookingFailed(envelope);
                break;
            case "BOOKING_CANCELLED":
                handleBookingCancelled(envelope);
                break;
            case "BOOKING_EXPIRED":
                handleBookingExpired(envelope);
                break;
        }
    }


    private void handleBookingConfirmed(EventEnvelope envelope) {
        // remove lock using above injected services
        // update availability projection
    }

    private void handleBookingFailed(EventEnvelope envelope) {
        // remove lock using above injected services
        // update availability projection
    }

    private void handleBookingCancelled(EventEnvelope envelope) {
        // remove lock using above injected services
        // update availability projection
    }

    private void handleBookingExpired(EventEnvelope envelope) {
        // remove lock using above injected services
        // update availability projection
    }


}
