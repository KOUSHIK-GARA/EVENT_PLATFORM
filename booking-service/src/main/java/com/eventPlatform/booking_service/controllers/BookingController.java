package com.eventPlatform.booking_service.controllers;

import com.eventPlatform.booking_service.DTOs.APIResponse;
import com.eventPlatform.booking_service.DTOs.booking.BookingDTO;
import com.eventPlatform.booking_service.DTOs.booking.BookingRequest;
import com.eventPlatform.booking_service.services.BookingService;
import com.eventPlatform.booking_service.utils.BookingServiceConstants;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("api/v1/bookings")
@RequiredArgsConstructor
public class BookingController {
    private final BookingService service;

    @PostMapping("/create-booking")
    public ResponseEntity<APIResponse<BookingDTO>> createBooking(@Valid @RequestBody BookingRequest requestInfo){
        BookingDTO booking = this.service.createBooking(requestInfo);
        APIResponse<BookingDTO> response = APIResponse.<BookingDTO>builder().success(true).data(booking).message(BookingServiceConstants.BOOKING_CREATED_MSG).build();
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @GetMapping
    public ResponseEntity<APIResponse<List<BookingDTO>>> fetchBookings(@Valid @RequestParam(required = false) UUID userId, @RequestParam(required = false) UUID showId) {
        List<BookingDTO> bookings = service.getAllBookings(userId, showId);
        APIResponse<List<BookingDTO>> response = APIResponse.<List<BookingDTO>>builder().success(true).data(bookings).message(BookingServiceConstants.BOOKINGS_FETCHED_MSG).build();
        return ResponseEntity.ok(response);
    }

    @PostMapping("/cancel-booking/{bookingId}")
    public ResponseEntity<APIResponse<Boolean>> cancelBooking(@Valid @PathVariable (value = "bookingId") UUID bookingId){
        Boolean canceled = this.service.cancelBooking(bookingId);
        APIResponse<Boolean> response = APIResponse.<Boolean>builder().success(true).data(canceled).message(BookingServiceConstants.BOOKING_CANCELED_MSG).build();
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }
}
