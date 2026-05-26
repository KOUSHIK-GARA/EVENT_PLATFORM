package com.eventPlatform.notification_service.kafkaEvents;

import lombok.*;

import java.time.LocalDateTime;
import java.util.UUID;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class EventEnvelope<T>{
    private UUID eventId;
    private String eventType;
    private String aggregateId;
    private LocalDateTime timeStamp;
    private T payload;
}
