package com.eventPlatform.booking_service.models;

import jakarta.persistence.*;
import lombok.*;

import java.math.BigDecimal;
import java.util.UUID;

@Entity
@Table(name="booking_items")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class BookingItem {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    @Column(name="booking_item_id")
    private UUID bookingItemId;
    @Column(name="booking_id",nullable = false)
    private UUID bookingId;
    @Column(name="show_id",nullable = false)
    private UUID showId;
    @Column(name="seat_id")
    private UUID seatId;
    @Column(name="category_id")
    private UUID categoryId;
    private Integer quantity;
    @Column(nullable = false)
    private BigDecimal price;

}
