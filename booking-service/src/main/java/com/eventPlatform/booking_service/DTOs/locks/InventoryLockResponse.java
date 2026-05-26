package com.eventPlatform.booking_service.DTOs.locks;

import com.eventPlatform.booking_service.enums.InventoryType;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class InventoryLockResponse {
    private String reservationToken;
    private LocalDateTime expiresAt;
    private Boolean isCategoryLocked;
}
