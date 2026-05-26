package com.eventPlatform.booking_service.models;

import com.eventPlatform.booking_service.enums.BookingStatus;
import com.eventPlatform.booking_service.enums.InventoryType;
import jakarta.persistence.*;
import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.UUID;

@Entity
@Table(name="bookings")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Booking {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    @Column(name="booking_id")
    private UUID bookingId;
    @Column(name="show_id", nullable = false)
    private UUID showId;
    @Column(name="user_id", nullable = false)
    private UUID userId;
    @Column(name="total_amount")
    private BigDecimal totalAmount;
    @Column(nullable = false)
    private String currency;
    @Enumerated(EnumType.STRING)
    @Column(name="booking_status", nullable = false)
    private BookingStatus bookingStatus;
    @Version
    private Integer version;
    @Column(name="reservation_token")
    private String reservationToken;
    @Column(name="expires_at")
    private LocalDateTime expiresAt;

    @Column(name="booking_type")
    @Enumerated(EnumType.STRING)
    private InventoryType inventoryType;

    @Column(name="created_at")
    private LocalDateTime createdAt;
    @Column(name="updated_at")
    private LocalDateTime updatedAt;

    @PrePersist
    public void onCreate(){
        this.createdAt = LocalDateTime.now();
        this.updatedAt = LocalDateTime.now();
    }

    @PreUpdate
    public void onUpdate(){
        this.updatedAt = LocalDateTime.now();
    }

}
