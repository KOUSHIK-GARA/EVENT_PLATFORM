package com.eventPlatform.payment_service.services;

import com.eventPlatform.payment_service.dtos.GatewayResponse;
import com.eventPlatform.payment_service.dtos.PaymentRequest;
import com.eventPlatform.payment_service.dtos.PaymentResponse;
import com.eventPlatform.payment_service.enums.PaymentStatus;
import com.eventPlatform.payment_service.exceptions.PaymentFailureException;
import com.eventPlatform.payment_service.exceptions.PaymentNotFoundException;
import com.eventPlatform.payment_service.kafkaEvents.EventEnvelope;
import com.eventPlatform.payment_service.models.Payment;
import com.eventPlatform.payment_service.models.PaymentAttempt;
import com.eventPlatform.payment_service.repositories.PaymentAttemptRepository;
import com.eventPlatform.payment_service.repositories.PaymentRepository;
import com.eventPlatform.payment_service.strategy.PaymentStrategy;
import com.eventPlatform.payment_service.strategy.PaymentStrategyFactory;
import com.eventPlatform.payment_service.utils.PaymentServiceConstants;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
@RequiredArgsConstructor
public class PaymentImplementation implements PaymentService{
    private final PaymentStrategyFactory paymentStrategyFactory;
    private final PaymentRepository repository;
    private final PaymentAttemptRepository paymentAttemptRepository;
    private final ModelMapper modelMapper;
    @Value("${payment.max_retries}")
    private int maxRetries;

    @Override
    @Transactional
    public PaymentResponse payAmount(PaymentRequest requestInfo) {
        Payment payment = this.repository.findByBookingId(requestInfo.getBookingId()).orElseGet(()-> this.createPayment(requestInfo));
        if(payment.getPaymentStatus() == PaymentStatus.SUCCESS){
            return modelMapper.map(payment, PaymentResponse.class);
        }
        for(int i = 0; i < this.maxRetries; i++){
            PaymentAttempt  attempt = this.createPaymentAttempt(payment.getPaymentId());
            GatewayResponse gatewayResponse = this.paymentStrategyFactory.getStrategy(requestInfo.getPaymentMode()).processPayment(requestInfo);
            if(gatewayResponse.isSuccess()){
                payment.setPaymentStatus(PaymentStatus.SUCCESS);
                payment.setGatewayTransactionId(gatewayResponse.getGatewayTransactionId());
                payment = this.repository.save(payment);
                attempt.setStatus(PaymentStatus.SUCCESS);
                attempt.setResponseCode(gatewayResponse.getResponseCode());
                this.paymentAttemptRepository.save(attempt);
                return this.modelMapper.map(payment,PaymentResponse.class);
            }
            attempt.setStatus(PaymentStatus.FAILED);
            attempt.setResponseCode(gatewayResponse.getResponseCode());
            this.paymentAttemptRepository.save(attempt);
            //exponential backoff
            if(i < maxRetries - 1) {
                try {
                    long backoffTime = (long) Math.pow(2, i) * 100; // 100ms, 200ms, 400ms
                    Thread.sleep(backoffTime);
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                }
            }
        }
        payment.setPaymentStatus(PaymentStatus.FAILED);
        payment = this.repository.save(payment);
        throw new PaymentFailureException(PaymentServiceConstants.PAYMENT_FAILURE_MSG,this.modelMapper.map(payment,PaymentResponse.class));
    }


    private Payment createPayment(PaymentRequest requestInfo){
        Payment payment = Payment.builder()
                .bookingId(requestInfo.getBookingId()).amount(requestInfo.getAmount())
                .paymentStatus(PaymentStatus.INITIATED).paymentMode(requestInfo.getPaymentMode()).build();
        payment = this.repository.save(payment);
        return  payment;
    }

    private PaymentAttempt createPaymentAttempt(UUID paymentId){
        PaymentAttempt attempt = PaymentAttempt.builder().paymentId(paymentId).build();
        attempt = this.paymentAttemptRepository.save(attempt);
        return attempt;
    }

    @Override
    public void initiateRefund(EventEnvelope envelope) {
        UUID paymentId = UUID.fromString(envelope.getAggregateId());
        Payment payment =this.repository.findById(paymentId).orElseThrow(()-> new PaymentNotFoundException(PaymentServiceConstants.PAYMENT_NOT_FOUND));
        //implement initiate logic
    }

    @Override
    public void rejectPaymentRequest(EventEnvelope envelope) {
        UUID paymentId = UUID.fromString(envelope.getAggregateId());
        Payment payment =this.repository.findById(paymentId).orElseThrow(()-> new PaymentNotFoundException(PaymentServiceConstants.PAYMENT_NOT_FOUND));
        //implement reject payment request logic

    }
}

