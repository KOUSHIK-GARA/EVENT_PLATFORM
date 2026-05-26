package com.eventPlatform.inventory_service.repositories;

import com.eventPlatform.inventory_service.models.CategoryInventory;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface CategoryInventoryRepository extends JpaRepository<CategoryInventory, UUID> {
}
