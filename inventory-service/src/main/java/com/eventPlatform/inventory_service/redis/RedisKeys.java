package com.eventPlatform.inventory_service.redis;

import java.util.UUID;

public final class RedisKeys {
    private RedisKeys() {}

    public static String getSeatLock(UUID showId, UUID seatId) {
        return String.format("seat_lock:%s:%s", showId, seatId);
    }

    public static String getCategoryLock(UUID showId, UUID categoryId) {
        return String.format("category_inventory:%s:%s", showId, categoryId);
    }
}
