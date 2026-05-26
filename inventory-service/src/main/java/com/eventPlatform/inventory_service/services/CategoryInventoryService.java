package com.eventPlatform.inventory_service.services;

import com.eventPlatform.inventory_service.dtos.locks.InventoryLockRequest;
import com.eventPlatform.inventory_service.dtos.locks.InventoryLockResponse;

import java.util.UUID;

public interface CategoryInventoryService {
    public InventoryLockResponse reserveCategory(InventoryLockRequest requestInfo);
    public void releaseCategory(InventoryLockRequest requestInfo);
}
