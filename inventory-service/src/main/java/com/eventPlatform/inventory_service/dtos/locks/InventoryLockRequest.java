package com.eventPlatform.inventory_service.dtos.locks;

import com.eventPlatform.inventory_service.enums.InventoryType;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.List;
import java.util.UUID;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class InventoryLockRequest {
    @NotNull
    private UUID showId;
    private InventoryType inventoryType;
    private List<UUID> seatIds;
    private String reservationToken;
    private UUID categoryId;
    private Integer quantity;
}
