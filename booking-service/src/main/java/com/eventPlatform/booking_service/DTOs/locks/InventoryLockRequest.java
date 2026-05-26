package com.eventPlatform.booking_service.DTOs.locks;

import com.eventPlatform.booking_service.enums.InventoryType;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import lombok.*;

import java.util.List;
import java.util.UUID;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class InventoryLockRequest {
    @NotNull
    private UUID showId;
    @NotNull
    private InventoryType type;
    private List<UUID> seatIds;
    private String reservationToken;
    private UUID categoryId;
    private Integer quantity;

}
