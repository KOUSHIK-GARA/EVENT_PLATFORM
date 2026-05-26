package com.eventPlatform.inventory_service.services;

import com.eventPlatform.inventory_service.dtos.locks.InventoryLockRequest;
import com.eventPlatform.inventory_service.dtos.locks.InventoryLockResponse;
import com.eventPlatform.inventory_service.enums.InventoryType;
import com.eventPlatform.inventory_service.exceptions.LockFailureException;
import com.eventPlatform.inventory_service.redis.RedisKeys;
import com.eventPlatform.inventory_service.utils.InventoryServiceConstants;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.data.redis.core.script.DefaultRedisScript;
import org.springframework.stereotype.Service;

import java.time.Duration;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class SeatInventoryImplementation implements  SeatInventoryService{
    private final StringRedisTemplate redisTemplate;
    private final DefaultRedisScript<Long> redisUnlockScript;
    @Value("${redis.lock-duration-in-minutes}")
    private Integer lockDuration;
    @Override
    public InventoryLockResponse reserveSeats(InventoryLockRequest requestInfo) {
        String reservationToken = UUID.randomUUID().toString();
        List<UUID> lockedSeatIds = new ArrayList<>();
        List<UUID> requestedSeatIds = requestInfo.getSeatIds();
        Collections.sort(requestedSeatIds); //avoids deadlock scenarios
        for(UUID seatId : requestedSeatIds){
            String redisLockKey = RedisKeys.getSeatLock(requestInfo.getShowId(),seatId);
            Boolean success =  this.redisTemplate.opsForValue().setIfAbsent(redisLockKey,reservationToken, Duration.ofMinutes(this.lockDuration));
            if(Boolean.FALSE.equals(success)){
                this.releaseSeats(requestInfo);
                throw new LockFailureException(InventoryServiceConstants.SEAT_LOCK_RESERVE_ERROR + ":" + InventoryServiceConstants.SEATS_NOT_AVAILABLE);
            }
            lockedSeatIds.add(seatId);
        }
        return new InventoryLockResponse(reservationToken, LocalDateTime.now().plusMinutes(this.lockDuration), null);
    }

    @Override
    public void releaseSeats(InventoryLockRequest requestInfo) {
        for(UUID seatId : requestInfo.getSeatIds()){
            String redisLockKey =RedisKeys.getSeatLock(requestInfo.getShowId(),seatId);
            Long result = redisTemplate.execute(this.redisUnlockScript, Collections.singletonList(redisLockKey),requestInfo.getReservationToken());
            if(result == null || result == 0){
                throw new LockFailureException(InventoryServiceConstants.SEAT_LOCK_RELEASE_ERROR);
            }
        }
    }
}
