package com.eventPlatform.payment_service.exceptions;

import com.eventPlatform.payment_service.dtos.APIResponse;
import com.eventPlatform.payment_service.dtos.PaymentResponse;
import com.eventPlatform.payment_service.utils.PaymentServiceConstants;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalExceptionHandler {
    @ExceptionHandler(PaymentFailureException.class)
    public ResponseEntity<APIResponse<PaymentResponse>> handlePaymentFailure(PaymentFailureException exception){
        APIResponse<PaymentResponse> response = APIResponse.<PaymentResponse>builder().success(false).data(exception.getPaymentResponse()).message(exception.getMessage()).build();
        return ResponseEntity.status(HttpStatus.GATEWAY_TIMEOUT).body(response);
    }

    @ExceptionHandler(PaymentNotFoundException.class)
    public ResponseEntity<APIResponse<PaymentResponse>> handlePaymentNotFound(PaymentNotFoundException exception){
        APIResponse<PaymentResponse> response = APIResponse.<PaymentResponse>builder().success(false).message(exception.getMessage()).build();
        return ResponseEntity.status(HttpStatus.OK).body(response);
    }
}
