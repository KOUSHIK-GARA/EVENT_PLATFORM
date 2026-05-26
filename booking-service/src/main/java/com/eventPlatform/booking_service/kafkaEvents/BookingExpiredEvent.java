package com.eventPlatform.booking_service.kafkaEvents;

import com.eventPlatform.booking_service.enums.BookingStatus;
import com.eventPlatform.booking_service.enums.InventoryType;
import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.UUID;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class BookingExpiredEvent {
    private UUID bookingId;
    private UUID showId;
    private UUID userId;
    private InventoryType inventoryType;
    private BigDecimal totalAmount;
    private BookingStatus bookingStatus;
    private String reservationToken;
    private LocalDateTime expiresAt;
}
