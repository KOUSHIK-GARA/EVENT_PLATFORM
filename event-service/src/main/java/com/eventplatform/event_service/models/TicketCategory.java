package com.eventplatform.event_service.models;

import jakarta.persistence.*;
import lombok.*;

import java.math.BigDecimal;
import java.util.UUID;

@Entity
@Table(name="ticket_categories", uniqueConstraints = {
        @UniqueConstraint(name = "uq_category_name_per_venue", columnNames = {"show_id","name"})
})
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class TicketCategory {
    @Id
    @Column(name="category_id")
    private UUID categoryId;
    @Column(name="show_id", nullable = false)
    private UUID showId;
    @Column(nullable = false)
    private String name;
    @Column(name="total_capacity")
    private int totalCapacity;
    private BigDecimal price;
}
