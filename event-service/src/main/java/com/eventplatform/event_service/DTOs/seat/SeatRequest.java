package com.eventplatform.event_service.DTOs.seat;

import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.UUID;
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class SeatRequest {
    @NotNull
    private UUID sectionId;
    @NotNull
    private Integer rowNumber;
    @NotNull
    private Integer seatNumber;
}
