package com.eventPlatform.inventory_service.models;

import com.eventPlatform.inventory_service.enums.SeatStatus;
import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;
import java.util.UUID;

@Entity
@Table(name="seat_inventory")
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class SeatInventory {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    @Column(name="seat_inventory_id")
    private UUID seatInventoryId;
    @Column(name="show_id", nullable = false)
    private UUID showId;
    @Column(name="seat_id", nullable = false)
    private UUID seatId;
    @Enumerated(EnumType.STRING)
    private SeatStatus status;
    @Column(name="updated_at", nullable = false)
    private LocalDateTime updatedAt;


    @PreUpdate
    public void onUpdate(){
        this.updatedAt = LocalDateTime.now();
    }

}
