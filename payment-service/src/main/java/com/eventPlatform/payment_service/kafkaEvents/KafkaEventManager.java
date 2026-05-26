package com.eventPlatform.payment_service.kafkaEvents;

import com.eventPlatform.payment_service.enums.PaymentEvents;
import com.eventPlatform.payment_service.models.Payment;
import com.eventPlatform.payment_service.models.PaymentOutbox;
import com.eventPlatform.payment_service.repositories.PaymentOutboxRepository;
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
public class KafkaEventManager {
    private ModelMapper modelMapper;
    private ObjectMapper objectMapper;
    private PaymentOutboxRepository outboxRepository;


    @Transactional
    public void buildPaymentSuccessEvent(Payment payment) throws JsonProcessingException {
        PaymentSuccessEvent payload = this.modelMapper.map(payment,PaymentSuccessEvent.class);
        EventEnvelope eventEnvelope = this.buildEventEnvelope(payment, PaymentEvents.PAYMENT_SUCCESS, payload);
        PaymentOutbox outboxItem = PaymentOutbox.builder()
                .outboxId(eventEnvelope.getEventId())
                .aggregateId(payment.getPaymentId().toString())
                .eventType(PaymentEvents.PAYMENT_SUCCESS.name())
                .payload(objectMapper.writeValueAsString(eventEnvelope))
                .status("PENDING")
                .build();
        this.outboxRepository.save(outboxItem);
    }

    @Transactional
    public void buildPaymentFailureEvent(Payment payment) throws JsonProcessingException {
        PaymentFailureEvent payload = this.modelMapper.map(payment,PaymentFailureEvent.class);
        EventEnvelope eventEnvelope = this.buildEventEnvelope(payment, PaymentEvents.PAYMENT_FAILURE, payload);
        PaymentOutbox outboxItem = PaymentOutbox.builder()
                .outboxId(eventEnvelope.getEventId())
                .aggregateId(payment.getPaymentId().toString())
                .eventType(PaymentEvents.PAYMENT_FAILURE.name())
                .payload(objectMapper.writeValueAsString(eventEnvelope))
                .status("PENDING")
                .build();
        this.outboxRepository.save(outboxItem);
    }

    public <T> EventEnvelope<T> buildEventEnvelope(Payment payment,PaymentEvents eventType, T payload ){
        return EventEnvelope.<T>builder()
                .eventId(UUID.randomUUID())
                .timeStamp(LocalDateTime.now())
                .aggregateId(payment.getPaymentId().toString())
                .payload(payload)
                .build();
    }
}
