package com.eventplatform.event_service.DTOs.show;

import jakarta.validation.constraints.NotNull;
import lombok.*;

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
