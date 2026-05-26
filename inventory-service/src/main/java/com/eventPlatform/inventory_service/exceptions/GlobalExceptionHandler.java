package com.eventPlatform.inventory_service.exceptions;


import com.eventPlatform.inventory_service.dtos.APIResponse;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalExceptionHandler {
    @ExceptionHandler(IRNotFoundException.class)
    public ResponseEntity<APIResponse<Void>> handleIRNotFound(IRNotFoundException exception){
        APIResponse<Void> response = APIResponse.<Void>builder().success(false).message(exception.getMessage()).build();
        return  ResponseEntity.status(HttpStatus.NOT_FOUND).body(response);
    }

    @ExceptionHandler(IRNotAvailableException.class)
    public ResponseEntity<APIResponse<Void>> handleIRNotAvailable(IRNotAvailableException exception){
        APIResponse<Void> response = APIResponse.<Void>builder().success(false).message(exception.getMessage()).build();
        return  ResponseEntity.status(HttpStatus.CONFLICT).body(response);
    }

    @ExceptionHandler(LockFailureException.class)
    public ResponseEntity<APIResponse<Void>> handleLockFailure(LockFailureException exception){
        APIResponse<Void> response = APIResponse.<Void>builder().success(false).data(null).message(exception.getMessage()).build();
        return  ResponseEntity.status(HttpStatus.CONFLICT).body(response);
    }
}
