package com.eventplatform.event_service.DTOs.event;

import com.eventplatform.event_service.enums.EventType;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;

@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
public class EventRequest {
    private String title;
    private String description;
    private EventType eventType;
    private Integer duration;
}
