package com.eventPlatform.payment_service.controllers;

import com.eventPlatform.payment_service.dtos.APIResponse;
import com.eventPlatform.payment_service.dtos.PaymentRequest;
import com.eventPlatform.payment_service.dtos.PaymentResponse;
import com.eventPlatform.payment_service.services.PaymentService;
import com.eventPlatform.payment_service.utils.PaymentServiceConstants;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping(value = "api/v1/payments")
@RequiredArgsConstructor
public class PaymentController {

    private final PaymentService service;

    @PostMapping("/pay-amount")
    public ResponseEntity<APIResponse<PaymentResponse>> payAmount(@Valid  @RequestBody PaymentRequest requestInfo){
        PaymentResponse paymentResponse = this.service.payAmount(requestInfo);
        APIResponse<PaymentResponse> response = APIResponse.<PaymentResponse>builder().success(true).data(paymentResponse).message(PaymentServiceConstants.PAYMENT_SUCCESS_MSG).build();
        return  ResponseEntity.status(HttpStatus.CREATED).body(response);
    }
}
