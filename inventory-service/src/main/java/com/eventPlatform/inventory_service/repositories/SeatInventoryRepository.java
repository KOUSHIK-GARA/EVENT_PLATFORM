package com.eventPlatform.inventory_service.repositories;

import com.eventPlatform.inventory_service.models.SeatInventory;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface SeatInventoryRepository extends JpaRepository<SeatInventory, UUID> {
}
