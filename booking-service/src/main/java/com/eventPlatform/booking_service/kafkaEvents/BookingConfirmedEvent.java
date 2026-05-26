package com.eventPlatform.booking_service.kafkaEvents;

import com.eventPlatform.booking_service.enums.BookingEvents;
import com.eventPlatform.booking_service.enums.BookingStatus;
import com.eventPlatform.booking_service.enums.InventoryType;
import com.eventPlatform.booking_service.models.Booking;
import lombok.*;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.UUID;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class BookingConfirmedEvent {
    private UUID bookingId;
    private UUID showId;
    private UUID userId;
    private InventoryType inventoryType;
    private BigDecimal totalAmount;
    private BookingStatus bookingStatus;
    private String reservationToken;


}
