package com.eventPlatform.inventory_service.services;

import com.eventPlatform.inventory_service.dtos.locks.InventoryLockRequest;
import com.eventPlatform.inventory_service.dtos.locks.InventoryLockResponse;

import java.util.List;
import java.util.UUID;

public interface SeatInventoryService {
    public InventoryLockResponse reserveSeats(InventoryLockRequest requestInfo);
    public void releaseSeats(InventoryLockRequest requestInfo);
}
