package com.eventPlatform.payment_service.kafkaEvents;

import com.eventPlatform.payment_service.services.PaymentService;
import com.fasterxml.jackson.databind.ObjectMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class BookingEventsConsumer {
    private final ObjectMapper objectMapper;
    private PaymentService paymentService;

    @KafkaListener(topics="${spring.topics.booking-events}", groupId = "${spring.kafka.consumer.group-id}")
    public void consumeBookingEvents(String message) throws Exception{
        EventEnvelope envelope = objectMapper.readValue(message, EventEnvelope.class);
        switch(envelope.getEventType()){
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

    private void handleBookingFailed(EventEnvelope envelope) {
        this.paymentService.initiateRefund(envelope);
    }

    private void handleBookingCancelled(EventEnvelope envelope) {
        this.paymentService.initiateRefund(envelope);
    }

    private void handleBookingExpired(EventEnvelope envelope) {
        this.paymentService.rejectPaymentRequest(envelope);
    }


}
