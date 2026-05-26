package com.eventPlatform.inventory_service.controllers;

import com.eventPlatform.inventory_service.dtos.APIResponse;
import com.eventPlatform.inventory_service.dtos.locks.InventoryLockRequest;
import com.eventPlatform.inventory_service.dtos.locks.InventoryLockResponse;
import com.eventPlatform.inventory_service.enums.InventoryType;
import com.eventPlatform.inventory_service.services.CategoryInventoryService;
import com.eventPlatform.inventory_service.services.SeatInventoryService;
import com.eventPlatform.inventory_service.utils.InventoryServiceConstants;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("api/v1/inventory")
@RequiredArgsConstructor
public class InventoryController {
    private final SeatInventoryService seatInventoryService;
    private final CategoryInventoryService categoryInventoryService;

    @PostMapping("/reserve-seats")
    public ResponseEntity<APIResponse<InventoryLockResponse>> reserveSeats(@Valid @RequestBody InventoryLockRequest requestInfo){
        InventoryLockResponse reservation = this.seatInventoryService.reserveSeats(requestInfo);
        APIResponse<InventoryLockResponse> response = APIResponse.<InventoryLockResponse>builder().success(true).data(reservation).message(InventoryServiceConstants.CAPTURED_SEAT_LOCK).build();
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @PostMapping("/reserve-category")
    public ResponseEntity<APIResponse<InventoryLockResponse>> reserveCategory(@Valid @RequestBody InventoryLockRequest requestInfo){
        InventoryLockResponse reservation= this.categoryInventoryService.reserveCategory(requestInfo);
        APIResponse<InventoryLockResponse> response = APIResponse.<InventoryLockResponse>builder().success(true).data(reservation).message(InventoryServiceConstants.CAPTURED_SEAT_LOCK).build();
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @PostMapping("/release-seats")
    public ResponseEntity<APIResponse<Void>> releaseSeats(@Valid @RequestBody InventoryLockRequest requestInfo){
        this.seatInventoryService.releaseSeats(requestInfo);
        APIResponse<Void> response = APIResponse.<Void>builder().success(true).message(InventoryServiceConstants.RELEASED_SEAT_LOCK).build();
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }


    @PostMapping("/release-category")
    public ResponseEntity<APIResponse<Void>> releaseCategory(@Valid @RequestBody InventoryLockRequest requestInfo){
        this.categoryInventoryService.releaseCategory(requestInfo);
        APIResponse<Void> response = APIResponse.<Void>builder().success(true).message(InventoryServiceConstants.RELEASED_SEAT_LOCK).build();
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

}
