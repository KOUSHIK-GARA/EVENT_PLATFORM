package com.eventPlatform.notification_service.kafkaEvents;

import com.eventPlatform.notification_service.services.NotificationService;
import com.fasterxml.jackson.databind.ObjectMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class BookingEventsConsumer {
    private final ObjectMapper objectMapper;
    private NotificationService notificationService;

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
        // send booking confirmed notification
    }

    private void handleBookingFailed(EventEnvelope envelope) {
        // send booking failed notification using above injected service
    }

    private void handleBookingCancelled(EventEnvelope envelope) {
        // send booking cancelled notification using above injected service
    }

    private void handleBookingExpired(EventEnvelope envelope) {
        // send booking expired notification using above injected service
    }


}
