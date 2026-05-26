package com.eventPlatform.booking_service.kafkaEvents;

import lombok.*;
import org.springframework.cglib.core.Local;

import java.time.LocalDateTime;
import java.util.UUID;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class EventEnvelope <T>{
    private UUID eventId;
    private String eventType;
    private String aggregateId;
    private LocalDateTime timeStamp;
    private T payload;
}
