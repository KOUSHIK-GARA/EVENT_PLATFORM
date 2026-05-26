package com.eventPlatform.booking_service.DTOs.showInfo;

import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.List;
import java.util.UUID;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class ShowInfoRequest {
    @NotNull
    private UUID showId;
    private List<UUID> seatIds;
    private UUID categoryId;
}
