package com.eventPlatform.booking_service.DTOs.booking;

import com.eventPlatform.booking_service.enums.BookingStatus;
import com.eventPlatform.booking_service.enums.InventoryType;
import jakarta.persistence.Column;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class BookingRequest {
    @NotNull
    private UUID showId;
    @NotNull
    private UUID userId;
    private double totalAmount;
    @NotBlank
    private String currency;
    @NotEmpty
    private List<UUID> seatIds;
    @NotNull
    private UUID categoryId;
    @NotNull
    private Integer quantity;
}
