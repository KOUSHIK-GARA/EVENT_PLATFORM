package com.eventPlatform.inventory_service.models;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;
import java.util.UUID;

@Entity
@Table(name="category_inventory")
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class CategoryInventory {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    @Column(name="category_inventory_id")
    private UUID categoryInventoryId;
    @Column(name="show_id",nullable = false)
    private UUID showId;
    @Column(name="show_id",nullable = false)
    private UUID categoryId;
    @Column(name="available_count")
    private Integer availableCount;
    @Column(name="total_capacity")
    private Integer totalCapacity;
    @Column(name="updated_at",nullable = false)
    private LocalDateTime updatedAt;

    @PreUpdate
    public void onUpdate(){
        this.updatedAt = LocalDateTime.now();
    }
}
