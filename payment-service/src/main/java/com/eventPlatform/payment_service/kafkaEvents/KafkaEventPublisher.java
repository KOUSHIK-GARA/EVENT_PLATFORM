package com.eventPlatform.payment_service.kafkaEvents;

import com.eventPlatform.payment_service.models.PaymentOutbox;
import com.eventPlatform.payment_service.repositories.PaymentOutboxRepository;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class KafkaEventPublisher {
    /*
       A poller service that reads the payment outbox tables
       and publishes them into kafka topics
     */

    private final KafkaTemplate kafkaTemplate;
    private PaymentOutboxRepository repository;
    private ObjectMapper objectMapper;
    private PaymentOutboxRepository outboxRepository;
    @Value("${topics.payment-events}")
    private String paymentTopic;


    @Scheduled(fixedDelayString = "${topics.base-delay")
    @Transactional
    public void publishEvents() {
        List<PaymentOutbox> events = this.repository.findTop50ByStatusOrderByCreatedAtAsc("PENDING");
        for(PaymentOutbox event : events){
            try {
                EventEnvelope eventEnvelope = this.objectMapper.readValue(event.getPayload(), EventEnvelope.class);
                this.kafkaTemplate.send(this.paymentTopic,eventEnvelope.getAggregateId(),eventEnvelope);
                event.setStatus("SUCCESS");
            }
            catch (Exception ex){
                event.setStatus("FAILED");
            }
            this.repository.save(event);
        }
    }
}
