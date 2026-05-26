package com.eventPlatform.booking_service.DTOs.booking;

import com.eventPlatform.booking_service.enums.BookingStatus;
import com.eventPlatform.booking_service.enums.InventoryType;
import jakarta.persistence.Column;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.UUID;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class BookingDTO {
    private UUID bookingId;
    private UUID showId;
    private UUID userId;
    private BigDecimal totalAmount;
    private String currency;
    private BookingStatus bookingStatus;
    private String reservationToken;
    private Integer version;
    private InventoryType inventoryType;
    private LocalDateTime expiresAt;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}
