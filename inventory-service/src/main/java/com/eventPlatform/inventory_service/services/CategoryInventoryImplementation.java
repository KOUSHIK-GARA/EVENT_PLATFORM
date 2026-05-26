package com.eventPlatform.inventory_service.services;

import com.eventPlatform.inventory_service.dtos.locks.InventoryLockRequest;
import com.eventPlatform.inventory_service.dtos.locks.InventoryLockResponse;
import com.eventPlatform.inventory_service.exceptions.LockFailureException;
import com.eventPlatform.inventory_service.redis.RedisKeys;
import com.eventPlatform.inventory_service.utils.InventoryServiceConstants;
import lombok.RequiredArgsConstructor;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
@RequiredArgsConstructor
public class CategoryInventoryImplementation implements CategoryInventoryService{
    private final StringRedisTemplate redisTemplate;
    @Override
    public InventoryLockResponse reserveCategory(InventoryLockRequest requestInfo) {
        String redisLockKey = RedisKeys.getCategoryLock(requestInfo.getShowId(), requestInfo.getCategoryId());
        Long remaining = this.redisTemplate.opsForValue().decrement(redisLockKey,requestInfo.getQuantity());
        if(remaining == null || remaining == 0){
            this.releaseCategory(requestInfo);
            throw new LockFailureException(InventoryServiceConstants.CATEGORY_CAPACITY_FULL);
        }
        return null;
    }

    @Override
    public void releaseCategory(InventoryLockRequest requestInfo) {
        String redisLockKey = RedisKeys.getCategoryLock(requestInfo.getShowId(), requestInfo.getCategoryId());
        this.redisTemplate.opsForValue().increment(redisLockKey, requestInfo.getQuantity());
    }
}
