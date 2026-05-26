package com.eventplatform.event_service.DTOs.event;

import com.eventplatform.event_service.enums.EventType;
import jakarta.persistence.Column;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;
import java.util.UUID;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class EventDTO {
    @NotNull
    private UUID eventId;
    @NotBlank
    private String title;
    @NotBlank
    private String description;
    @NotBlank
    private EventType eventType;
    @NotNull
    private Integer duration;
    @NotNull
    private LocalDateTime createdAt;
    @NotNull
    private LocalDateTime updatedAt;

}
