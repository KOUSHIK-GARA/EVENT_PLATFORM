package com.eventPlatform.booking_service.kafkaEvents;

import com.eventPlatform.booking_service.services.BookingService;
import com.fasterxml.jackson.databind.ObjectMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class PaymentsEventsConsumer {
    private final ObjectMapper objectMapper;
    private BookingService bookingService;

    @KafkaListener(topics="${spring.topics.payment-events}", groupId = "${spring.kafka.consumer.group-id}")
    public void consumePaymentEvents(String message) throws Exception{
        EventEnvelope envelope = objectMapper.readValue(message, EventEnvelope.class);
        switch(envelope.getEventType()){
            case "PAYMENT_SUCCESS":
                handlePaymentSuccess(envelope);
                break;
            case "PAYMENT_FAILED":
                handlePaymentFailure(envelope);
                break;
        }
    }

    private void handlePaymentSuccess(EventEnvelope envelope) {
        this.bookingService.confirmBooking(envelope);
    }

    private void handlePaymentFailure(EventEnvelope envelope) {
        this.bookingService.rollbackBooking(envelope);
    }


}
