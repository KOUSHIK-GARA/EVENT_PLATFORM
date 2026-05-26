package com.eventPlatform.booking_service.kafkaEvents;

import com.eventPlatform.booking_service.models.BookingOutbox;
import com.eventPlatform.booking_service.repositories.BookingOutboxRepository;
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
public class kafkaEventPublisher {
    /*
          A poller service that reads the outbox tables and sends events
          into kafka topics.
     */


    private final KafkaTemplate<String,Object> kafkaTemplate;
    private final BookingOutboxRepository repository;
    private final ObjectMapper objectMapper;
    @Value("${topics.booking-events}")
    private String bookingTopic;


    @Scheduled(fixedDelayString = "${topics.base-delay")
    @Transactional
    public void publishEvents(){
        List<BookingOutbox> events = this.repository.findTop50ByStatusOrderByCreatedAtAsc("PENDING");
        for(BookingOutbox event : events){
            try {
                EventEnvelope eventEnvelope = this.objectMapper.readValue(event.getPayload(), EventEnvelope.class);
                this.kafkaTemplate.send(this.bookingTopic,eventEnvelope.getAggregateId(),eventEnvelope);
                event.setStatus("SUCCESS");
            }
            catch (Exception ex){
                event.setStatus("FAILED");
            }
            this.repository.save(event);
        }

    }


}
