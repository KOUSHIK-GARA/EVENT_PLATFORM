package com.eventPlatform.booking_service.utils;

import com.eventPlatform.booking_service.DTOs.booking.BookingDTO;
import com.eventPlatform.booking_service.DTOs.booking.BookingRequest;
import com.eventPlatform.booking_service.DTOs.locks.InventoryLockRequest;
import com.eventPlatform.booking_service.DTOs.showInfo.ShowInfoResponse;
import com.eventPlatform.booking_service.enums.InventoryType;
import com.eventPlatform.booking_service.enums.ShowStatus;
import com.eventPlatform.booking_service.exceptions.InvalidBookingRequestException;
import com.eventPlatform.booking_service.externalClients.InventoryServiceClient;
import com.eventPlatform.booking_service.models.Booking;
import org.modelmapper.ModelMapper;

import java.math.BigDecimal;
import java.util.Map;
import java.util.UUID;


public class Helper {

    public BigDecimal calculateBill(Map<UUID, BigDecimal> seatPrices){
        return seatPrices.values().stream().reduce(BigDecimal.ZERO, BigDecimal::add);
    }

    public void validateShowDetails(ShowInfoResponse showDetails){
        if (showDetails == null || !showDetails.getShowStatus().equals(ShowStatus.OPEN)) {
            throw new InvalidBookingRequestException(BookingServiceConstants.INVALID_SHOW_DETAILS);
        }
    }

    public void validateSeatRequest(BookingRequest request) {
        if (request.getSeatIds() == null || request.getSeatIds().isEmpty()) {
            throw new InvalidBookingRequestException(BookingServiceConstants.INVALID_SEATS);
        }
    }

    public void validateCategoryRequest(BookingRequest request) {
        if (request.getCategoryId() == null || request.getQuantity() == null) {
            throw new InvalidBookingRequestException(BookingServiceConstants.INVALID_CATEGORY);
        }
    }

    public BookingDTO convertToBookingDTO(ModelMapper modelMapper, Booking booking){
        return modelMapper.map(booking, BookingDTO.class);
    }

    public BookingRequest convertToBookingRequest(ModelMapper modelMapper, Booking booking){
        return modelMapper.map(booking, BookingRequest.class);
    }

    public InventoryLockRequest createSeatLockRequest(BookingRequest bookingInfo, InventoryType type){
        return InventoryLockRequest.builder()
                .type(type).showId(bookingInfo.getShowId())
                .seatIds(bookingInfo.getSeatIds())
                .build();
    }

    public InventoryLockRequest createCategoryLockRequest(BookingRequest bookingInfo, InventoryType type){
        return InventoryLockRequest.builder()
                .type(type).showId(bookingInfo.getShowId())
                .categoryId(bookingInfo.getCategoryId())
                .quantity(bookingInfo.getQuantity())
                .build();
    }

    public void removeLocks(ModelMapper modelMapper, InventoryServiceClient inventoryServiceClient, Booking booking){
        InventoryLockRequest lockRequest;
        // Seat based booking
        if (booking.getReservationToken() != null) {
            lockRequest = this.createSeatLockRequest(this.convertToBookingRequest(modelMapper,booking),InventoryType.SEAT_BASED);
            inventoryServiceClient.release(lockRequest);
        }
        // Category based booking
        else {
            lockRequest = this.createSeatLockRequest(this.convertToBookingRequest(modelMapper,booking),InventoryType.CATEGORY_BASED);
            inventoryServiceClient.release(lockRequest);
        }
    }


}
