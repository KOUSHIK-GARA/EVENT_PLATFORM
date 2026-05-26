package com.eventPlatform.booking_service.exceptions;

import com.eventPlatform.booking_service.DTOs.APIResponse;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalExcpetionHandler {

    @ExceptionHandler(BookingResourceNotFoundException.class)
    public ResponseEntity<APIResponse<Void>> handleResourceNotFound(BookingResourceNotFoundException exception){
        APIResponse<Void> response = APIResponse.<Void>builder().success(false).message(exception.getMessage()).build();
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(response);
    }

    @ExceptionHandler(BookingResourceNotAvailableException.class)
    public ResponseEntity<APIResponse<Void>> handleResourceNotAvailable(BookingResourceNotAvailableException exception){
        APIResponse<Void> response = APIResponse.<Void>builder().success(false).message(exception.getMessage()).build();
        return ResponseEntity.status(HttpStatus.NOT_ACCEPTABLE).body(response);
    }

    @ExceptionHandler(BookingFailedException.class)
    public ResponseEntity<APIResponse<Void>> handleBookingFailed(BookingFailedException exception){
        APIResponse<Void> response = APIResponse.<Void>builder().success(false).message(exception.getMessage()).build();
        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(response);
    }

    @ExceptionHandler(InvalidBookingRequestException.class)
    public ResponseEntity<APIResponse<Void>> handleInvalidBookingRequest(InvalidBookingRequestException exception){
        APIResponse<Void> response = APIResponse.<Void>builder().success(false).message(exception.getMessage()).build();
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(response);
    }
    @ExceptionHandler(IllegalStateException.class)
    public ResponseEntity<APIResponse<Void>> handleIllegalStateTransition(IllegalStateException exception){
        APIResponse<Void> response = APIResponse.<Void>builder().success(false).message(exception.getMessage()).build();
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(response);
    }
}
