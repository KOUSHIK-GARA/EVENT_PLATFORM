package com.eventPlatform.booking_service.DTOs.showInfo;

import com.eventPlatform.booking_service.enums.InventoryType;
import com.eventPlatform.booking_service.enums.ShowStatus;
import lombok.*;

import java.math.BigDecimal;
import java.util.Map;
import java.util.UUID;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ShowInfoResponse {
    private UUID showId;
    private ShowStatus showStatus;
    private String currency;
    private Map<UUID, BigDecimal> seatPrices;
    private BigDecimal categoryPrice;
    private InventoryType inventoryType;

}
